package net.reluxa.myfarm.rest.server.server;

import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Component
@Log4j2
public class ServerRepositoryRedis implements ServerRepository {
    private final RedisTemplate<String, String> redisTemplate;
    private final Duration serverTimeoutDuration;
    private final Duration serverSessionLoadLockDuration;

    @Autowired
    public ServerRepositoryRedis(
        RedisTemplate<String, String> redisTemplate,
        @Value("${myfarm.server.timeoutDuration:PT10S}") Duration serverTimeoutDuration,
        @Value("${myfarm.server.sessionLoadLockDuration:PT2S}") Duration serverSessionLoadLockDuration
    ) {
        this.redisTemplate = redisTemplate;
        this.serverTimeoutDuration = serverTimeoutDuration;
        this.serverSessionLoadLockDuration = serverSessionLoadLockDuration;
    }

    @Override
    public void upsert(@NotNull UUID id, @NotNull String name, int amount) {
        this.redisTemplate.opsForValue().set(
            serverKey(id),
            name,
            this.serverTimeoutDuration
        );

        this.redisTemplate.opsForValue().set(
            serverSizeKey(id),
            Integer.toString(amount),
            this.serverTimeoutDuration
        );
    }

    @Override
    public void handleSessionLoad(@NotNull UUID id) {
        this.redisTemplate.opsForValue().set(
            serverSessionLoadKey(id),
            String.valueOf(System.currentTimeMillis()),
            this.serverSessionLoadLockDuration
        );
    }

    @Override
    public void invalidate(@NotNull UUID id) {
        this.redisTemplate.delete(serverKey(id));
    }

    @Override
    public @NotNull List<Server> findAvailableServers() {
        Set<String> servers = this.redisTemplate.keys("server:*");
        if (servers == null || servers.isEmpty()) {
            return List.of();
        }

        List<String> serverList = new ArrayList<>(servers);
        List<String> locks = this.redisTemplate.opsForValue().multiGet(serverSessionLoadKeys(serverList));
        if (locks == null || locks.isEmpty()) {
            return mapServers(serverList);
        }

        List<String> validServers = new ArrayList<>();
        for (int i = 0; i < serverList.size(); i++) {
            if (locks.get(i) == null) {
                validServers.add(serverList.get(i));
            }
        }

        return mapServers(validServers);
    }

    private @NotNull List<Server> mapServers(@NotNull List<String> serverKeys) {
        List<String> serverValues = this.redisTemplate.opsForValue().multiGet(serverKeys);
        if (serverValues == null) {
            return List.of();
        }

        List<String> serverSizeValues = this.redisTemplate.opsForValue().multiGet(serverKeys.stream().map(s -> {
            return s.replace("server:", "server-size:");
        }).toList());

        List<Server> servers = new ArrayList<>();
        for (int i = 0; i < serverKeys.size(); i++) {
            String key = serverKeys.get(i);
            String value = serverValues.get(i);
            if (value == null) {
                log.warn("Server key {} has no associated value!", key);
                continue;
            }

            int size = 0;
            if (serverSizeValues != null && i < serverSizeValues.size()) {
                String sizeValue = serverSizeValues.get(i);
                if (sizeValue != null) {
                    try {
                        size = Integer.parseInt(sizeValue);
                    } catch (NumberFormatException ignored) {
                    }
                }
            }

            UUID id = UUID.fromString(key.substring(7)); // "server:".length() == 7
            servers.add(new ServerEntity(id, value, size));
        }

        return servers;
    }

    private @NotNull String serverKey(@NotNull UUID id) {
        return "server:" + id;
    }

    private @NotNull String serverSizeKey(@NotNull UUID id) {
        return "server-size:" + id;
    }

    private @NotNull String serverSessionLoadKey(@NotNull UUID id) {
        return "server:" + id + ":lastSessionLoad";
    }

    private @NotNull List<String> serverSessionLoadKeys(@NotNull List<String> serverKeyList) {
        List<String> keys = new ArrayList<>(serverKeyList.size());
        for (String serverKey : serverKeyList) {
            keys.add(serverKey + ":lastSessionLoad");
        }
        return keys;
    }
}
