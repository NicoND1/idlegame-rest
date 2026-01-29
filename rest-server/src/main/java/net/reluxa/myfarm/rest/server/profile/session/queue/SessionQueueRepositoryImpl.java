package net.reluxa.myfarm.rest.server.profile.session.queue;

import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Log4j2
@Component
public class SessionQueueRepositoryImpl implements SessionQueueRepository {
    private final RedisTemplate<String, String> redisTemplate;
    private final Duration queueTimeoutDuration;

    @Autowired
    public SessionQueueRepositoryImpl(
        RedisTemplate<String, String> redisTemplate,
        @Value("${myfarm.queue.timeoutDuration:PT10S}") Duration queueTimeoutDuration
    ) {
        this.redisTemplate = redisTemplate;
        this.queueTimeoutDuration = queueTimeoutDuration;
    }

    @Override
    public @NotNull List<SessionQueueEntry> getAllEntries() {
        Set<String> players = this.redisTemplate.opsForZSet().range(playersKey(), 0, -1);
        if (players == null || players.isEmpty()) {
            return List.of();
        }

        List<String> sessionIds = this.redisTemplate.opsForValue().multiGet(players.stream().map(this::entryKey).toList());
        if (sessionIds == null || sessionIds.size() != players.size()) {
            this.redisTemplate.opsForZSet().remove(playersKey(), players.toArray());
            return List.of();
        }

        List<SessionQueueEntry> entries = new ArrayList<>(players.size());
        int index = 0;
        for (String playerId : players) {
            String sessionId = sessionIds.get(index);
            if (sessionId != null) {
                entries.add(new SessionQueueEntry(
                    UUID.fromString(playerId),
                    UUID.fromString(sessionId),
                    index,
                    false
                ));
            } else {
                this.redisTemplate.opsForZSet().remove(playersKey(), playerId);
            }

            index++;
        }
        return entries;
    }

    @Override
    public void enqueue(@NotNull UUID playerId, @NotNull UUID sessionId) {
        this.redisTemplate.opsForValue().set(
            entryKey(playerId.toString()),
            sessionId.toString(),
            this.queueTimeoutDuration
        );

        this.redisTemplate.opsForZSet().add(
            playersKey(),
            playerId.toString(),
            new Date().getTime()
        );
    }

    @Override
    public void deleteEntry(@NotNull UUID playerId) {
        deleteEntries(List.of(playerId));
    }

    @Override
    public void deleteEntries(@NotNull List<UUID> playerIds) {
        this.redisTemplate.opsForZSet().remove(
            playersKey(),
            playerIds.stream().map(UUID::toString).toArray()
        );
    }

    private @NotNull String playersKey() {
        return "session-queue:players";
    }

    private @NotNull String entryKey(@NotNull String playerId) {
        return "session-queue:player:" + playerId;
    }
}
