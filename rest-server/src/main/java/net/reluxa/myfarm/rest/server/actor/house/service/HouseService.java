package net.reluxa.myfarm.rest.server.actor.house.service;

import net.reluxa.myfarm.rest.server.actor.house.HouseEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface HouseService {
    @NotNull HouseEntity create(@NotNull UUID profileId, @NotNull String name);

    @NotNull Collection<HouseEntity> findByProfile(@NotNull UUID profileId);

    @NotNull Optional<HouseEntity> find(@NotNull UUID id);
}
