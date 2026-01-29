package net.reluxa.myfarm.rest.server.resource.container.service;

import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerInternalEntryService {
    @NotNull ResourceContainerTransfer transfer(@NotNull UUID containerId, @NotNull ResourceStakeServer stake, boolean failInsufficientInput);

    @NotNull List<ResourceContainerTransfer> doTransfers(@NotNull List<UUID> preferredContainerIds, @NotNull ResourceStakeServer stake, boolean failInsufficientInput);
}
