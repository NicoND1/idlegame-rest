package net.reluxa.myfarm.rest.server.server;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ServerRepository {
    void upsert(@NotNull UUID id, @NotNull String name, int amount);

    void handleSessionLoad(@NotNull UUID id);

    void invalidate(@NotNull UUID id);

    @NotNull List<Server> findAvailableServers();
}
