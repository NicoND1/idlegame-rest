package net.reluxa.myfarm.rest.server.resource.factory.production.service;

import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceProductionManageService {
    @NotNull ResourceProductionEntity setDuration(@NotNull UUID productionId, long newDuration);

    @NotNull ResourceProductionEntity collect(@NotNull UUID productionId);

    @NotNull ResourceProductionEntity setRunning(@NotNull UUID productionId, boolean running);

    @NotNull ResourceProductionEntity finish(@NotNull UUID productionId);

    @NotNull ResourceProductionEntity spoil(@NotNull UUID productionId);
}
