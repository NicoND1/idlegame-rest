package net.reluxa.myfarm.rest.server.resource.container.rank.service;

import net.reluxa.myfarm.rest.server.resource.container.rank.ResourceContainerRankEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerRankService {
    @NotNull Optional<ResourceContainerRankEntity> find(@NotNull UUID resourceContainerId, @NotNull UUID resourceId);
}
