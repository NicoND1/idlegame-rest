package net.reluxa.myfarm.rest.client.resource.offer;

import net.reluxa.myfarm.resource.offer.ResourceOfferRestrictionDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferConsumeRequest;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceOfferRestrictionRestConsumer extends RestConsumer {
    @NotNull Flux<ResourceOfferRestrictionDto> findAll(@NotNull UUID profileId);

    @NotNull Mono<ResourceTransferResponse<ResourceOfferRestrictionDto>> consume(@NotNull ResourceOfferConsumeRequest request);
}
