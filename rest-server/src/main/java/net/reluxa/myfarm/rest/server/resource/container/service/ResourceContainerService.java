package net.reluxa.myfarm.rest.server.resource.container.service;

import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerService {
    @NotNull ResourceContainerEntity create();

    @NotNull ResourceContainerEntity create(@NotNull ResourceStake defaultStake);

    @NotNull Optional<ResourceContainerEntity> find(@NotNull UUID id);

    void evictCache(@NotNull UUID id);
}
