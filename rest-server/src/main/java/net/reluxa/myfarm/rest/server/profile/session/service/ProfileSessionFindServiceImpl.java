package net.reluxa.myfarm.rest.server.profile.session.service;

import jakarta.annotation.PostConstruct;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionEntity;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionRepository;
import net.reluxa.myfarm.rest.server.profile.session.service.timeout.ProfileSessionTimeoutRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ProfileSessionFindServiceImpl implements ProfileSessionFindService {
    private final ProfileSessionRepository sessionRepository;
    private final ProfileSessionTimeoutRepository sessionTimeoutRepository;

    @Autowired
    public ProfileSessionFindServiceImpl(ProfileSessionRepository sessionRepository, ProfileSessionTimeoutRepository sessionTimeoutRepository) {
        this.sessionRepository = sessionRepository;
        this.sessionTimeoutRepository = sessionTimeoutRepository;
    }

    @Override
    public @NotNull Optional<ProfileSessionEntity> findActive(@NotNull UUID profileId) {
        return this.sessionRepository.findActive(profileId).filter(session -> {
            assert session.getId() != null;
            return this.sessionTimeoutRepository.exists(session.getId());
        });
    }

    @Override
    public @NotNull Optional<ProfileSessionEntity> findLastActive(@NotNull UUID profileId) {
        return this.sessionRepository.findLastActive(profileId);
    }

    @Override
    public @NotNull Collection<ProfileSessionEntity> findByProfile(@NotNull UUID profileId) {
        return this.sessionRepository.findByProfile_Id(profileId);
    }

    @Override
    @CachePut(value = "profileSession", key = "#id")
    public @NotNull Optional<ProfileSessionEntity> find(@NotNull UUID id) {
        return this.sessionRepository.findById(id);
    }

    @PostConstruct
    public void init() {
        for (ProfileSessionEntity profileSessionEntity : this.sessionRepository.findByTimeDeletedIsNull()) {
            if (profileSessionEntity.getId() != null) {
                log.debug("Testing session timeout for old session {}", profileSessionEntity.getId());
                this.sessionTimeoutRepository.ping(profileSessionEntity.getId(), profileSessionEntity.getStartTick());
            }
        }
    }
}
