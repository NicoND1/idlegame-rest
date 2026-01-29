package net.reluxa.myfarm.rest.server.level.service;

import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface LevelIncreaseService {
    @NotNull LevelHolderEntity startIncrease(@NotNull UUID holderId, @Nullable Long duration);

    @NotNull LevelHolderEntity setIncreaseDuration(@NotNull UUID holderId, long duration);

    @NotNull LevelHolderEntity setIncreaseRunStatus(@NotNull UUID holderId, boolean running);

    @NotNull LevelHolderEntity finishIncrease(@NotNull UUID holderId);

    @NotNull LevelHolderEntity setExperience(@NotNull UUID holderId, double experience, @Nullable Integer level, @Nullable Integer levelIncreases);
}
