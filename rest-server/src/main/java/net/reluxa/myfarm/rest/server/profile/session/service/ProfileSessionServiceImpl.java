package net.reluxa.myfarm.rest.server.profile.session.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.maybemc.meybee.api.protocol.PacketSender;
import net.maybemc.meybee.api.protocol.atarget.PacketTarget;
import net.reluxa.myfarm.MyFarm;
import net.reluxa.myfarm.profile.session.ProfileSessionOwner;
import net.reluxa.myfarm.profile.session.protocol.ProfileSessionCreateRequestPacket;
import net.reluxa.myfarm.profile.session.protocol.ProfileSessionDeletedPacket;
import net.reluxa.myfarm.profile.session.protocol.ProfileSessionMemberAddPacket;
import net.reluxa.myfarm.profile.session.protocol.ProfileSessionSendPacket;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionAlreadyClaimedException;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionAlreadyDeletedException;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionAlreadyLoadedException;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionNotAvailableException;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionEntity;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionOwnerEntity;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionOwnerRepository;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionRepository;
import net.reluxa.myfarm.rest.server.profile.session.queue.service.SessionQueueService;
import net.reluxa.myfarm.rest.server.profile.session.service.timeout.ProfileSessionTimeoutRepository;
import net.reluxa.myfarm.rest.server.server.service.ServerService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ProfileSessionServiceImpl implements ProfileSessionService {
    private final ProfileService profileService;
    private final ProfileSessionFindService sessionFindService;
    private final ProfileSessionRepository sessionRepository;
    private final ProfileSessionOwnerRepository sessionOwnerRepository;
    private final PacketSender packetSender;
    private final ProfileSessionTimeoutRepository sessionTimeoutRepository;
    private final SessionQueueService queueService;
    private final ServerService serverService;

    @Autowired
    public ProfileSessionServiceImpl(ProfileService profileService, ProfileSessionFindService sessionFindService, ProfileSessionRepository sessionRepository, ProfileSessionOwnerRepository sessionOwnerRepository, PacketSender packetSender, ProfileSessionTimeoutRepository sessionTimeoutRepository, SessionQueueService queueService, ServerService serverService) {
        this.profileService = profileService;
        this.sessionFindService = sessionFindService;
        this.sessionRepository = sessionRepository;
        this.sessionOwnerRepository = sessionOwnerRepository;
        this.packetSender = packetSender;
        this.sessionTimeoutRepository = sessionTimeoutRepository;
        this.queueService = queueService;
        this.serverService = serverService;
    }

    @Override
    @Transactional
    @Caching(evict = {
        @CacheEvict(value = "activeProfileSession", key = "#profileId"),
        @CacheEvict(value = "profileSession", key = "#result.id")
    })
    public @NotNull ProfileSessionEntity create(@NotNull UUID profileId, @NotNull UUID member) {
        ProfileEntity profile = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);

        log.info("Creating (or finding) session for profile {} and member {}", profileId, member);

        if (this.serverService.getAvailableServers().isEmpty()) {
            log.info("No available servers to create session for profile {}", profileId);
            throw new ProfileSessionNotAvailableException();
        }

        Optional<ProfileSessionEntity> activeSession = this.sessionFindService.findActive(profileId);
        ProfileSessionEntity profileSessionEntity = activeSession.orElseGet(() -> createSession(profile));

        // TODO: actually differentiate between creating sessions, and adding members to existing ones
        Set<UUID> members = new HashSet<>(profileSessionEntity.getMembers());
        members.add(member);
        profileSessionEntity.setMembers(members);
        log.debug("Added member {} to session {} (now: {})", member, profileSessionEntity.getId(), members.size());

        this.sessionRepository.save(profileSessionEntity);

        if (activeSession.isEmpty() || profileSessionEntity.getOwner() == null) {
            this.queueService.join(member, Objects.requireNonNull(profileSessionEntity.getId()));
        } else {
            String serverName = profileSessionEntity.getOwner().getServiceName();
            this.packetSender.sendPacket(new ProfileSessionMemberAddPacket(profileId, member).target(PacketTarget.server(serverName)));
            this.packetSender.sendPacket(new ProfileSessionSendPacket(member, serverName));
        }

        assert profileSessionEntity.getId() != null;
        this.sessionTimeoutRepository.ping(profileSessionEntity.getId(), profileSessionEntity.getStartTick());

        return profileSessionEntity;
    }

    @Override
    public @NotNull ProfileSessionEntity addMember(@NotNull UUID sessionId, @NotNull UUID member) {
        ProfileSessionEntity sessionEntity = this.sessionFindService.find(sessionId).orElseThrow(EntityNotFoundException::new);
        sessionEntity.getMembers().add(member);

        this.sessionRepository.save(sessionEntity);
        return sessionEntity;
    }

    private @NotNull ProfileSessionEntity createSession(@NotNull ProfileEntity profile) {
        log.info("Creating new session for profile {}", profile.getId());

        ProfileSessionEntity session = new ProfileSessionEntity();
        session.setTimeCreated(new Date());
        session.setProfile(profile);
        session.setMembers(new HashSet<>());

        fillLastSession(profile, session);
        this.sessionRepository.save(session);
        return session;
    }

    private void fillLastSession(@NotNull ProfileEntity profile, @NotNull ProfileSessionEntity session) {
        assert profile.getId() != null;
        this.sessionFindService.findLastActive(profile.getId()).ifPresent(lastActiveSession -> {
            assert lastActiveSession.getEndTick() != null;

            session.setStartTick(lastActiveSession.getEndTick());
            Date timeDeleted = lastActiveSession.getTimeDeleted();
            if (timeDeleted == null) {
                log.warn("Last session {} has no timeDeleted", lastActiveSession);
                return;
            }

            Date currentTime = new Date();
            int bulkTicks = (int) ((currentTime.getTime() - timeDeleted.getTime()) / MyFarm.TICK_DURATION);
            session.setBulkTicks(bulkTicks);

            log.info("Filled session {} with last session {} (bulkTicks: {})", session.getId(), lastActiveSession.getId(), bulkTicks);
        });
    }

    @Override
    @Transactional
    @Caching(put = {
        @CachePut(value = "activeProfileSession", key = "#result.id"),
        @CachePut(value = "profileSession", key = "#sessionId")
    })
    public @NotNull ProfileEntity claim(@NotNull UUID sessionId, @NotNull ProfileSessionOwner owner) {
        log.info("Claiming session {} for owner {}", sessionId, owner.getServiceName());

        ProfileSessionEntity sessionEntity = this.sessionFindService.find(sessionId).orElseThrow(EntityNotFoundException::new);
        if (sessionEntity.getOwner() != null) {
            throw new ProfileSessionAlreadyClaimedException();
        }

        ProfileSessionOwnerEntity ownerEntity = new ProfileSessionOwnerEntity();
        ownerEntity.setTimeCreated(new Date());
        ownerEntity.setServiceName(owner.getServiceName());
        ownerEntity.setServiceId(owner.getServiceId());

        this.sessionOwnerRepository.save(ownerEntity);

        sessionEntity.setOwner(ownerEntity);
        this.sessionRepository.save(sessionEntity);

        for (UUID member : sessionEntity.getMembers()) {
            this.queueService.leave(member);
        }

        ProfileEntity profile = sessionEntity.getProfile();
        this.packetSender.sendPacket(
            new ProfileSessionCreateRequestPacket(profile.getId(), sessionId)
                .target(PacketTarget.server(owner.getServiceName()))
        );

        return profile;
    }

    @Override
    @Transactional
    @Caching(put = {
        @CachePut(value = "activeProfileSession", key = "#result.id"),
        @CachePut(value = "profileSession", key = "#sessionId")
    })
    public @NotNull ProfileEntity finishLoad(@NotNull UUID sessionId) {
        log.debug("Finishing load of session {}", sessionId);

        ProfileSessionEntity sessionEntity = this.sessionFindService.find(sessionId).orElseThrow(EntityNotFoundException::new);
        if (sessionEntity.isLoaded()) {
            throw new ProfileSessionAlreadyLoadedException();
        }

        sessionEntity.setTimeLoaded(new Date());
        this.sessionRepository.save(sessionEntity);
        return sessionEntity.getProfile();
    }

    @Override
    @Transactional
    @Caching(evict = {
        @CacheEvict(value = "activeProfileSession", key = "#result.id"),
        @CacheEvict(value = "profileSession", key = "#sessionId")
    })
    public @NotNull ProfileEntity delete(@NotNull UUID sessionId, @Nullable Integer endTick) {
        log.info("Deleting session {} with end tick {}", sessionId, endTick);

        ProfileSessionEntity sessionEntity = this.sessionFindService.find(sessionId).orElseThrow(EntityNotFoundException::new);
        if (sessionEntity.isDeleted()) {
            throw new ProfileSessionAlreadyDeletedException();
        }

        sessionEntity.setTimeDeleted(new Date());
        sessionEntity.setEndTick(endTick);

        this.sessionRepository.save(sessionEntity);
        this.sessionTimeoutRepository.delete(sessionId);

        this.packetSender.sendPacket(new ProfileSessionDeletedPacket(sessionId).target(PacketTarget.group("myfarm")));

        log.info("Deleted session: {}", sessionEntity.getId());
        return sessionEntity.getProfile();
    }
}
