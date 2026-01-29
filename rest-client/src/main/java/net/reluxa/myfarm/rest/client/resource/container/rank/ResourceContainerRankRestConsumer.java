package net.reluxa.myfarm.rest.client.resource.container.rank;

import net.reluxa.myfarm.resource.container.rank.ResourceContainerRankDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerRankRestConsumer extends RestConsumer {
    @NotNull Mono<ResourceContainerRankDto> find(@NotNull UUID resourceContainerId, @NotNull String resource);
}
