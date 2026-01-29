package net.reluxa.myfarm.rest.server.server.service;

import net.reluxa.myfarm.rest.ping.ServerPing;
import net.reluxa.myfarm.rest.server.server.Server;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ServerService {
    void ping(@NotNull UUID id, @NotNull ServerPing ping);

    void handleSessionLoad(@NotNull Server server);

    void invalidate(@NotNull UUID id);

    @NotNull List<Server> getAvailableServers();
}
