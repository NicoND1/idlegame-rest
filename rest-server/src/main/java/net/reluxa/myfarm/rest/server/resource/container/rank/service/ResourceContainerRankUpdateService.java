package net.reluxa.myfarm.rest.server.resource.container.rank.service;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerRankUpdateService {
    void update(@NotNull UUID resourceContainerId);
}
