package net.reluxa.myfarm.rest.server.profile.session.service;

import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileSessionFindService {
    @NotNull Optional<ProfileSessionEntity> findActive(@NotNull UUID profileId);

    @NotNull Optional<ProfileSessionEntity> findLastActive(@NotNull UUID profileId);

    @NotNull Collection<ProfileSessionEntity> findByProfile(@NotNull UUID profileId);

    @NotNull Optional<ProfileSessionEntity> find(@NotNull UUID id);
}
