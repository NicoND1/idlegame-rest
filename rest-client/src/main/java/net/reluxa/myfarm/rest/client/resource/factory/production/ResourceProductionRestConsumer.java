package net.reluxa.myfarm.rest.client.resource.factory.production;

import net.reluxa.myfarm.resource.factory.production.ResourceProductionDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionBulkRequest;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceProductionRestConsumer extends RestConsumer {
    @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> create(@NotNull UUID factoryId, @NotNull CreateResourceProductionRequest request);

    @NotNull Mono<ProfileAndResourceTransferResponse<List<ResourceProductionDto>>> createBulk(@NotNull UUID factoryId, @NotNull CreateResourceProductionBulkRequest request);

    @NotNull Mono<Response<ResourceProductionDto>> setDuration(@NotNull UUID id, long duration);

    @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> collect(@NotNull UUID id);

    @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> collectAndDelete(@NotNull UUID id);

    @NotNull Mono<ProfileAndResourceTransferResponse<ResourceProductionDto>> delete(@NotNull UUID id);

    @NotNull Mono<Response<ResourceProductionDto>> setRunning(@NotNull UUID id, boolean running);

    @NotNull Mono<Response<ResourceProductionDto>> finish(@NotNull UUID id);

    @NotNull Mono<Response<ResourceProductionDto>> spoil(@NotNull UUID id);
}
