package net.reluxa.myfarm.rest.server.profile.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.ProfileRepository;
import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberEntity;
import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ProfileServiceImpl implements ProfileService {
    private final ProfileRepository profileRepository;
    private final ProfileMemberRepository memberRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Autowired
    public ProfileServiceImpl(ProfileRepository profileRepository, ProfileMemberRepository memberRepository, ApplicationEventPublisher eventPublisher) {
        this.profileRepository = profileRepository;
        this.memberRepository = memberRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    //@Cacheable(value = "profiles", key = "#owner")
    public @NotNull List<ProfileEntity> findForOwner(@NotNull UUID owner) {
        Collection<ProfileMemberEntity> members = this.memberRepository.findByUniqueId(owner);
        return members.stream()
            .map(ProfileMemberEntity::getProfile)
            .filter(profile -> !profile.isDeleted())
            .toList();
    }

    @Override
    //@Cacheable(value = "profile", key = "#id")
    public @NotNull Optional<ProfileEntity> findById(@NotNull UUID id) {
        return this.profileRepository.findById(id);
    }

    @Override
    public @NotNull ProfileEntity rename(@NotNull UUID id, @NotNull String name) {
        ProfileEntity profile = this.profileRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        profile.setName(name);
        this.profileRepository.save(profile);

        log.debug("Renamed profile {} to {}", id, name);
        return profile;
    }

    @Override
    public void delete(@NotNull UUID id) {
        log.debug("Deleting profile with id {}", id);
        ProfileEntity profile = this.profileRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        profile.setDeleted(true);

        this.eventPublisher.publishEvent(new ProfileDeleteEvent(id));

        this.profileRepository.save(profile);
        log.debug("Profile with id {} successfully deleted", id);
    }
}
