package net.reluxa.myfarm.rest.client.resource.factory.production;

import net.reluxa.myfarm.resource.factory.production.ResourceProductionDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionBulkRequest;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionRequest;
import net.reluxa.myfarm.rest.resource.factory.production.ResourceProductionAlreadyCollectedException;
import net.reluxa.myfarm.rest.resource.factory.production.ResourceProductionAlreadyFinishedException;
import net.reluxa.myfarm.rest.resource.factory.production.ResourceProductionAlreadySpoiledException;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ResourceProductionRestConsumerImpl extends AbstractRestConsumer implements ResourceProductionRestConsumer {
    public ResourceProductionRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> create(@NotNull UUID factoryId, @NotNull CreateResourceProductionRequest request) {
        return client().post()
            .uri("/productions/factory/{factoryId}/create", factoryId)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<List<ResourceProductionDto>>> createBulk(@NotNull UUID factoryId, @NotNull CreateResourceProductionBulkRequest request) {
        return client().post()
            .uri("/productions/factory/{factoryId}/create/bulk", factoryId)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ResourceProductionDto>> setDuration(@NotNull UUID id, long duration) {
        return client().post()
            .uri("/productions/find/id/{id}/set-duration", id)
            .bodyValue(duration)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> collect(@NotNull UUID id) {
        return client().post()
            .uri("/productions/find/id/{id}/collect", id)
            .retrieve()
            .onStatus(
                HttpStatus.CONFLICT::equals,
                response -> error(ResourceProductionAlreadyCollectedException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> collectAndDelete(@NotNull UUID id) {
        return client().post()
            .uri("/productions/find/id/{id}/collectAndDelete", id)
            .retrieve()
            .onStatus(
                HttpStatus.CONFLICT::equals,
                response -> error(ResourceProductionAlreadyCollectedException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> delete(@NotNull UUID id) {
        return client().delete()
            .uri("/productions/find/id/{id}", id)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ResourceProductionDto>> setRunning(@NotNull UUID id, boolean running) {
        return client().post()
            .uri("/productions/find/id/{id}/set-running", id)
            .bodyValue(running)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ResourceProductionDto>> finish(@NotNull UUID id) {
        return client().post()
            .uri("/productions/find/id/{id}/finish", id)
            .retrieve()
            .onStatus(
                HttpStatus.CONFLICT::equals,
                response -> error(ResourceProductionAlreadyFinishedException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ResourceProductionDto>> spoil(@NotNull UUID id) {
        return client().post()
            .uri("/productions/find/id/{id}/spoil", id)
            .retrieve()
            .onStatus(
                HttpStatus.CONFLICT::equals,
                response -> error(ResourceProductionAlreadySpoiledException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }
}
