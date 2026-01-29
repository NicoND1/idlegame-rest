package net.reluxa.myfarm.rest.server.contest;

import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Component
@Log4j2
public class ContestantRepositoryRedis implements ContestantRepository {
    private final RedisTemplate<String, String> redisTemplate;

    @Autowired
    public ContestantRepositoryRedis(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void addScore(@NotNull UUID player, double score) {
        this.redisTemplate.opsForZSet().add(
            contestantsKey(),
            player.toString(),
            score
        );
    }

    @Override
    public @NotNull Optional<Long> getPlacement(@NotNull UUID player) {
        return Optional.ofNullable(this.redisTemplate.opsForZSet().rank(
            contestantsKey(),
            player.toString()
        ));
    }

    @Override
    public @NotNull List<UUID> getTopContestants(int limit) {
        Set<String> range = this.redisTemplate.opsForZSet().range(
            contestantsKey(),
            0,
            limit - 1
        );

        if (range == null) {
            return List.of();
        }

        return range.stream().map(UUID::fromString).toList();
    }

    @Override
    public void invalidateAll() {
        this.redisTemplate.opsForZSet().popMax(contestantsKey(), Long.MAX_VALUE);
    }

    private @NotNull String contestantsKey() {
        return "contest:contestants";
    }
}
