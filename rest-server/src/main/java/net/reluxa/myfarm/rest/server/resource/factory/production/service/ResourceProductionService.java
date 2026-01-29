package net.reluxa.myfarm.rest.server.resource.factory.production.service;

import net.reluxa.myfarm.position.Position;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionBulkRequest;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceProductionService {
    @NotNull ResourceProductionEntity create(
        @NotNull UUID factoryId,
        @NotNull String name,
        @NotNull String producerName,
        @Nullable Double expReward,
        @Nullable Long duration,
        @NotNull ResourceStake stake,
        @NotNull Position position
    );

    @NotNull List<ResourceProductionEntity> createBulk(
        @NotNull UUID factoryId,
        @NotNull String name,
        @NotNull String producerName,
        @NotNull List<CreateResourceProductionBulkRequest.BulkEntry> entries
    );

    @NotNull Optional<ResourceProductionEntity> find(@NotNull UUID id);
}
