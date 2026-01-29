package net.reluxa.myfarm.rest.client.resource.offer;

import net.reluxa.myfarm.resource.offer.ResourceOfferRestrictionDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.resource.container.TransferInsufficientInputException;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferConsumeRequest;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferRestrictedException;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ResourceOfferRestrictionRestConsumerImpl extends AbstractRestConsumer implements ResourceOfferRestrictionRestConsumer {
    public ResourceOfferRestrictionRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Flux<ResourceOfferRestrictionDto> findAll(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/resource/offer/restriction", profileId)
            .retrieve()
            .bodyToFlux(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ResourceTransferResponse<ResourceOfferRestrictionDto>> consume(@NotNull ResourceOfferConsumeRequest request) {
        return client().post()
            .uri("/resource/offer/consume")
            .bodyValue(request)
            .retrieve()
            .onStatus(
                HttpStatus.EXPECTATION_FAILED::equals,
                response -> error(TransferInsufficientInputException.class)
            )
            .onStatus(
                HttpStatus.LOCKED::equals,
                response -> error(ResourceOfferRestrictedException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }
}
