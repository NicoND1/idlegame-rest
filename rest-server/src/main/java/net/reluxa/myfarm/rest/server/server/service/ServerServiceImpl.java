package net.reluxa.myfarm.rest.server.server.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.ping.ServerPing;
import net.reluxa.myfarm.rest.server.profile.session.service.timeout.ProfileSessionTimeoutRepository;
import net.reluxa.myfarm.rest.server.server.Server;
import net.reluxa.myfarm.rest.server.server.ServerRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ServerServiceImpl implements ServerService {
    private final ServerRepository serverRepository;
    private final ProfileSessionTimeoutRepository profileSessionTimeoutRepository;

    @Autowired
    public ServerServiceImpl(ServerRepository serverRepository, ProfileSessionTimeoutRepository profileSessionTimeoutRepository) {
        this.serverRepository = serverRepository;
        this.profileSessionTimeoutRepository = profileSessionTimeoutRepository;
    }

    @Override
    public void ping(@NotNull UUID id, @NotNull ServerPing ping) {
        log.debug("Received ping from server {}: {}", id, ping);

        this.profileSessionTimeoutRepository.multiPing(ping.getSessionPings().stream().collect(Collectors.toMap(
            ServerPing.SessionPing::getSessionId,
            ServerPing.SessionPing::getLastTick
        )));

        if (!ping.isShuttingDown()) {
            this.serverRepository.upsert(id, ping.getName(), ping.getSessionPings().size());
        }
    }

    @Override
    public void handleSessionLoad(@NotNull Server server) {
        this.serverRepository.handleSessionLoad(server.getId());
    }

    @Override
    public void invalidate(@NotNull UUID id) {
        this.serverRepository.invalidate(id);
    }

    @Override
    public @NotNull List<Server> getAvailableServers() {
        return this.serverRepository.findAvailableServers();
    }
}
