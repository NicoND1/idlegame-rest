package net.reluxa.myfarm.rest.server.resource.factory.production.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Primary
@Service
@Log4j2
// TODO: tests
public class ResourceProductionManageServiceImpl implements ResourceProductionManageService {
    private final ResourceProductionManageService internalService;

    @Autowired
    public ResourceProductionManageServiceImpl(@Qualifier("internal") ResourceProductionManageService internalService) {
        this.internalService = internalService;
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 10,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceProductionEntity setDuration(@NotNull UUID productionId, long newDuration) {
        return this.internalService.setDuration(productionId, newDuration);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 10,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceProductionEntity collect(@NotNull UUID productionId) {
        return this.internalService.collect(productionId);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 10,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceProductionEntity setRunning(@NotNull UUID productionId, boolean running) {
        return this.internalService.setRunning(productionId, running);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 10,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceProductionEntity finish(@NotNull UUID productionId) {
        return this.internalService.finish(productionId);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 10,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceProductionEntity spoil(@NotNull UUID productionId) {
        return this.internalService.spoil(productionId);
    }
}
