package net.reluxa.myfarm.rest.server.contest.service;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ContestantService {
    void addScore(@NotNull UUID player, double score);

    void invalidateAll();

    @NotNull Optional<Long> getPlacement(@NotNull UUID player);
}
