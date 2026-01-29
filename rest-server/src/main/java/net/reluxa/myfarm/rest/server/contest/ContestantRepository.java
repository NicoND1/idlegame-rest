package net.reluxa.myfarm.rest.server.contest;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ContestantRepository {
    void addScore(@NotNull UUID player, double score);

    @NotNull Optional<Long> getPlacement(@NotNull UUID player);

    @NotNull List<UUID> getTopContestants(int limit);

    void invalidateAll();
}
