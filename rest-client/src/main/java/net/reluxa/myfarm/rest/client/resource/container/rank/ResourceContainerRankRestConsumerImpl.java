package net.reluxa.myfarm.rest.client.resource.container.rank;

import net.reluxa.myfarm.resource.container.rank.ResourceContainerRankDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ResourceContainerRankRestConsumerImpl extends AbstractRestConsumer implements ResourceContainerRankRestConsumer {
    public ResourceContainerRankRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<ResourceContainerRankDto> find(@NotNull UUID resourceContainerId, @NotNull String resource) {
        return client().get()
            .uri(uriBuilder -> uriBuilder
                .path("/resource/container/find/id/{id}/rank/{resource}")
                .build(resourceContainerId, resource))
            .retrieve()
            .onStatus(
                HttpStatus.NOT_FOUND::equals,
                response -> Mono.empty()
            ).bodyToMono(ResourceContainerRankDto.class);
    }
}
