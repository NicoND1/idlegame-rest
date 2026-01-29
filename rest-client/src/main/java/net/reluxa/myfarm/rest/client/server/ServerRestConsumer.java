package net.reluxa.myfarm.rest.client.server;

import net.reluxa.myfarm.rest.client.RestConsumer;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ServerRestConsumer extends RestConsumer {
    @NotNull Mono<Void> ping(@NotNull UUID id, @NotNull String name, boolean shuttingDown, @NotNull Map<UUID, Integer> sessions);
}
