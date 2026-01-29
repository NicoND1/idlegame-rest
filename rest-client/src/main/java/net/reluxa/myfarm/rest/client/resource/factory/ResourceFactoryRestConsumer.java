package net.reluxa.myfarm.rest.client.resource.factory;

import net.reluxa.myfarm.resource.factory.ResourceFactoryDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.resource.factory.ResourceFactoryCreateRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceFactoryRestConsumer extends RestConsumer {
    @NotNull Mono<ProfileAndResourceTransferResponse<ResourceFactoryDto>> create(@NotNull UUID profileId, @NotNull ResourceFactoryCreateRequest request);

    @NotNull Mono<ProfileAndResourceTransferResponse<ResourceFactoryDto>> delete(@NotNull UUID profileId, @NotNull UUID factoryId);

    @NotNull Flux<ResourceFactoryDto> find(@NotNull UUID profileId);
}
