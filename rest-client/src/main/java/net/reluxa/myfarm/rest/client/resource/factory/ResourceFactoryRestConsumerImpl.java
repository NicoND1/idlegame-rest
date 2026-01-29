package net.reluxa.myfarm.rest.client.resource.factory;

import net.reluxa.myfarm.resource.factory.ResourceFactoryDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.resource.factory.ResourceFactoryCreateRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ResourceFactoryRestConsumerImpl extends AbstractRestConsumer implements ResourceFactoryRestConsumer {
    public ResourceFactoryRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<ResourceFactoryDto>> create(@NotNull UUID profileId, @NotNull ResourceFactoryCreateRequest request) {
        return client().post()
            .uri("/profile/find/id/{profileId}/factories", profileId)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<ResourceFactoryDto>> delete(@NotNull UUID profileId, @NotNull UUID factoryId) {
        return client().delete()
            .uri("/profile/find/id/{profileId}/factories/{factoryId}", profileId, factoryId)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Flux<ResourceFactoryDto> find(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/factories", profileId)
            .retrieve()
            .bodyToFlux(ResourceFactoryDto.class);
    }
}
