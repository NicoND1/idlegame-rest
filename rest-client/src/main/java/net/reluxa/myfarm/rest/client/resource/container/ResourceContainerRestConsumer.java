package net.reluxa.myfarm.rest.client.resource.container;

import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerRestConsumer extends RestConsumer {
    @NotNull Mono<ResourceTransferResponse<ResourceContainerTransferDto>> transfer(@NotNull UUID containerId, @NotNull ResourceStake stake, boolean failInsufficientInput);
}
