package net.reluxa.myfarm.rest.server.resource.factory.service;

import net.reluxa.myfarm.resource.factory.ResourceFactoryDto;
import net.reluxa.myfarm.resource.factory.production.ResourceProductionDto;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceFactoryService {
    @NotNull ResourceFactoryEntity create(@NotNull UUID profileId, @NotNull String name, @Nullable Integer level);

    @NotNull Collection<ResourceFactoryEntity> findByProfile(@NotNull UUID profileId);

    @NotNull Optional<ResourceFactoryEntity> find(@NotNull UUID id);

    @NotNull ProfileAndResourceTransferResponse<ResourceFactoryDto> deleteFactory(@NotNull UUID factoryId);

    @NotNull ProfileAndResourceTransferResponse<ResourceProductionDto> deleteProduction(@NotNull UUID factoryId, @NotNull UUID productionId);
}
