package net.reluxa.myfarm.rest.client.resource.container;

import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.resource.container.TransferInsufficientInputException;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ResourceContainerRestConsumerImpl extends AbstractRestConsumer implements ResourceContainerRestConsumer {
    public ResourceContainerRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<ResourceTransferResponse<ResourceContainerTransferDto>> transfer(@NotNull UUID containerId, @NotNull ResourceStake stake, boolean failInsufficientInput) {
        return client().post()
            .uri(uriBuilder -> uriBuilder
                .path("/resource/container/find/id/{id}/transfer")
                .queryParam("failInsufficientInput", failInsufficientInput)
                .build(containerId))
            .bodyValue(ResourceStakeDto.of(stake))
            .retrieve()
            .onStatus(
                HttpStatus.EXPECTATION_FAILED::equals,
                response -> error(TransferInsufficientInputException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }
}
