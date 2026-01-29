package net.reluxa.myfarm.rest.server.profile.session.queue.service;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface SessionQueueService {
    void join(@NotNull UUID playerId, @NotNull UUID sessionId);

    void leave(@NotNull UUID playerId);
}
