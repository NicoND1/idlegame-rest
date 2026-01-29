package net.reluxa.myfarm.rest.server.resource.factory.production.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.position.Position;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionBulkRequest;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceProductionServiceImpl implements ResourceProductionService {
    private final ResourceProductionInternalCreateService createService;
    private final ResourceProductionRepository resourceProductionRepository;

    @Autowired
    public ResourceProductionServiceImpl(ResourceProductionRepository resourceProductionRepository, ResourceProductionInternalCreateService createService) {
        this.createService = createService;
        this.resourceProductionRepository = resourceProductionRepository;
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull ResourceProductionEntity create(
        @NotNull UUID factoryId,
        @NotNull String name,
        @NotNull String producerName,
        @Nullable Double expReward,
        @Nullable Long duration,
        @NotNull ResourceStake stake,
        @NotNull Position position
    ) {
        return this.createService.create(factoryId, name, producerName, expReward, duration, stake, position);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull List<ResourceProductionEntity> createBulk(@NotNull UUID factoryId, @NotNull String name, @NotNull String producerName, @NotNull List<CreateResourceProductionBulkRequest.BulkEntry> entries) {
        return this.createService.createBulk(factoryId, name, producerName, entries);
    }

    @Override
    @CachePut(value = "resourceProduction", key = "#id")
    public @NotNull Optional<ResourceProductionEntity> find(@NotNull UUID id) {
        return this.resourceProductionRepository.findById(id);
    }
}
