package net.reluxa.myfarm.rest.client.server;

import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.ping.ServerPing;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ServerRestConsumerImpl extends AbstractRestConsumer implements ServerRestConsumer {
    public ServerRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<Void> ping(@NotNull UUID id, @NotNull String name, boolean shuttingDown, @NotNull Map<UUID, Integer> sessions) {
        return client().post()
            .uri("/server/{id}/ping", id)
            .bodyValue(new ServerPing(name, shuttingDown, sessions.entrySet().stream()
                .map(entry -> new ServerPing.SessionPing(entry.getKey(), entry.getValue()))
                .toList()))
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }
}
