package net.reluxa.myfarm.rest.server.profile.session.queue.service;

import net.reluxa.myfarm.rest.server.profile.session.queue.SessionQueueRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
public class SessionQueueServiceImpl implements SessionQueueService {
    private final SessionQueueRepository repository;

    @Autowired
    public SessionQueueServiceImpl(SessionQueueRepository repository) {
        this.repository = repository;
    }

    @Override
    public void join(@NotNull UUID playerId, @NotNull UUID sessionId) {
        this.repository.enqueue(playerId, sessionId);
    }

    @Override
    public void leave(@NotNull UUID playerId) {
        this.repository.deleteEntry(playerId);
    }
}
