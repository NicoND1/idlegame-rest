package net.reluxa.myfarm.rest.server.level.service;

import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface LevelHolderService {
    @NotNull Optional<LevelHolderEntity> find(@NotNull UUID id);

    @NotNull LevelHolderEntity create();

    @NotNull LevelHolderEntity create(@Nullable Integer level);
}
