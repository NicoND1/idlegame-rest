package net.reluxa.myfarm.rest.server.resource.container.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceContainerEntryServiceImpl implements ResourceContainerEntryService {
    private final ResourceContainerInternalEntryService internalEntryService;

    @Autowired
    public ResourceContainerEntryServiceImpl(ResourceContainerInternalEntryService internalEntryService) {
        this.internalEntryService = internalEntryService;
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceContainerTransfer transfer(@NotNull UUID containerId, @NotNull ResourceStakeServer stake, boolean failInsufficientInput) {
        return this.internalEntryService.transfer(containerId, stake.clone(), failInsufficientInput);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull List<ResourceContainerTransfer> doTransfers(@NotNull List<UUID> preferredContainerIds, @NotNull ResourceStakeServer stake, boolean failInsufficientInput) {
        return this.internalEntryService.doTransfers(preferredContainerIds, stake.clone(), failInsufficientInput);
    }
}
