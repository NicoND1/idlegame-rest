package net.reluxa.myfarm.rest.server.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.SmartLifecycle;
import redis.embedded.RedisServer;

import java.io.IOException;

/**
 * @author Nico_ND1
 */
@TestConfiguration
public class TestRedisConfig implements SmartLifecycle {
    private final RedisServer redisServer;
    private volatile boolean running = false;

    @Autowired
    public TestRedisConfig(RedisProperties redisProperties) throws IOException {
        this.redisServer = RedisServer.newRedisServer()
            .port(redisProperties.getPort())
            .setting("notify-keyspace-events Ex")
            .build();
    }

    @Override
    public void start() {
        if (!this.running) {
            try {
                this.redisServer.start();
                this.running = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void stop() {
        if (this.running) {
            try {
                this.redisServer.stop();
                this.running = false;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public boolean isRunning() {
        return this.running;
    }

    @Override
    public int getPhase() {
        return Integer.MIN_VALUE;
    }
}
