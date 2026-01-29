package net.reluxa.myfarm.rest.server.profile.service;

import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileService {
    @NotNull List<ProfileEntity> findForOwner(@NotNull UUID owner);

    @NotNull Optional<ProfileEntity> findById(@NotNull UUID id);

    @NotNull ProfileEntity rename(@NotNull UUID id, @NotNull String name);

    void delete(@NotNull UUID id);
}
