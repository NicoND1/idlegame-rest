package net.reluxa.myfarm.rest.server.profile.session.queue;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface SessionQueueRepository {
    @NotNull List<SessionQueueEntry> getAllEntries();

    void enqueue(@NotNull UUID playerId, @NotNull UUID sessionId);

    void deleteEntry(@NotNull UUID playerId);

    void deleteEntries(@NotNull List<UUID> playerIds);
}
