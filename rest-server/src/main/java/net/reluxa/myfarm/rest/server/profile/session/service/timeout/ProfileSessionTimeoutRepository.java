package net.reluxa.myfarm.rest.server.profile.session.service.timeout;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileSessionTimeoutRepository {
    boolean exists(@NotNull UUID sessionId);

    void ping(@NotNull UUID sessionId, int lastTick);

    void multiPing(@NotNull Map<UUID, Integer> pings);

    @NotNull Optional<Integer> findLastTick(@NotNull UUID sessionId);

    void delete(@NotNull UUID sessionId);

    boolean tryAcquireExpiryLock(@NotNull UUID sessionId);
}
