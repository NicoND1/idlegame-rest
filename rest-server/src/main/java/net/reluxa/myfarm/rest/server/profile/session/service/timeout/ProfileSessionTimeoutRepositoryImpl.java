package net.reluxa.myfarm.rest.server.profile.session.service.timeout;

import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.RedisOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SessionCallback;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Component
@Log4j2
public class ProfileSessionTimeoutRepositoryImpl implements ProfileSessionTimeoutRepository {
    private final RedisTemplate<String, String> redisTemplate;
    private final Duration timeoutDuration;

    @Autowired
    public ProfileSessionTimeoutRepositoryImpl(
        RedisTemplate<String, String> redisTemplate,
        @Value("${myfarm.session.timeoutDuration:PT10S}") Duration timeoutDuration
    ) {
        this.redisTemplate = redisTemplate;
        this.timeoutDuration = timeoutDuration;
    }

    @Override
    public boolean exists(@NotNull UUID sessionId) {
        return Boolean.TRUE.equals(this.redisTemplate.hasKey(sessionKey(sessionId)));
    }

    @Override
    public void ping(@NotNull UUID sessionId, int lastTick) {
        multiPing(Map.of(sessionId, lastTick));
    }

    @Override
    public void multiPing(@NotNull Map<UUID, Integer> pings) {
        this.redisTemplate.executePipelined(new SessionCallback<List<Object>>() {
            @Override
            public <K, V> List<Object> execute(@NotNull RedisOperations<K, V> operations) throws DataAccessException {
                for (Map.Entry<UUID, Integer> ping : pings.entrySet()) {
                    operations.opsForValue().set((K) sessionKey(ping.getKey()), (V) String.valueOf(ping.getValue()), timeoutDuration);
                    operations.opsForValue().set((K) sessionValueKey(ping.getKey()), (V) String.valueOf(ping.getValue()));
                }
                return null;
            }
        });
    }

    @Override
    public @NotNull Optional<Integer> findLastTick(@NotNull UUID sessionId) {
        String value = this.redisTemplate.opsForValue().get(sessionValueKey(sessionId));
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(Integer.parseInt(value));
    }

    @Override
    public void delete(@NotNull UUID sessionId) {
        this.redisTemplate.delete(sessionKey(sessionId));
    }

    @Override
    public boolean tryAcquireExpiryLock(@NotNull UUID sessionId) {
        return Boolean.TRUE.equals(this.redisTemplate.opsForValue().setIfAbsent(
            sessionKey(sessionId) + ":lock",
            "1",
            Duration.ofSeconds(5)
        ));
    }

    protected static @NotNull String sessionKeyPrefix() {
        return "profile-session:";
    }

    protected static @NotNull String sessionKey(@NotNull UUID sessionId) {
        return sessionKeyPrefix() + sessionId + ":timeout";
    }

    protected static @NotNull String sessionValueKey(@NotNull UUID sessionId) {
        return sessionKeyPrefix() + sessionId + ":timeout-value";
    }
}
