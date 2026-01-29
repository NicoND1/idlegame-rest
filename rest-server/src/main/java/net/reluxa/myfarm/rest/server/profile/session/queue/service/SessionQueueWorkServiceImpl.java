package net.reluxa.myfarm.rest.server.profile.session.queue.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.profile.session.queue.SessionQueueEntry;
import net.reluxa.myfarm.rest.server.profile.session.queue.SessionQueueRepository;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionService;
import net.reluxa.myfarm.rest.server.server.Server;
import net.reluxa.myfarm.rest.server.server.ServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class SessionQueueWorkServiceImpl implements SessionQueueWorkService {
    private final SessionQueueRepository repository;
    private final ServerRepository serverRepository;
    private final ProfileSessionService sessionService;

    @Autowired
    public SessionQueueWorkServiceImpl(SessionQueueRepository repository, ServerRepository serverRepository, ProfileSessionService sessionService) {
        this.repository = repository;
        this.serverRepository = serverRepository;
        this.sessionService = sessionService;
    }

    @Override
    public void work() {
        List<SessionQueueEntry> allEntries = this.repository.getAllEntries();
        if (allEntries.isEmpty()) return;

        Map<UUID, List<SessionQueueEntry>> entriesToProcess = new HashMap<>(allEntries.size());
        for (SessionQueueEntry queueEntry : allEntries) {
            if (queueEntry.isExpired()) {
                this.sessionService.delete(queueEntry.getSessionId(), null);
            } else {
                entriesToProcess.computeIfAbsent(queueEntry.getSessionId(), uuid -> new ArrayList<>()).add(queueEntry);
            }
        }

        if (entriesToProcess.isEmpty()) return;
        List<Server> availableServers = new ArrayList<>(this.serverRepository.findAvailableServers()
            .stream()
            .sorted(Comparator.comparingInt(Server::getSize))
            .toList());

        log.debug("Found {} available servers for {} session queue entries", availableServers.size(), entriesToProcess.size());
        while (!availableServers.isEmpty() && !entriesToProcess.isEmpty()) {
            UUID sessionId = entriesToProcess.keySet().iterator().next();
            List<SessionQueueEntry> entries = entriesToProcess.remove(sessionId);
            Server server = availableServers.removeFirst();

            log.debug("Claiming session {} on server {} for {} queue entries", sessionId, server.getId(), entries.size());

            this.sessionService.claim(sessionId, server);
            for (SessionQueueEntry queueEntry : entries) {
                this.repository.deleteEntry(queueEntry.getPlayerId());
            }
            this.serverRepository.handleSessionLoad(server.getId());
        }
    }
}
