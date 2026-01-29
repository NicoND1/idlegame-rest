package net.reluxa.myfarm.rest.client.level;

import net.reluxa.myfarm.level.LevelHolderDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.level.ExperienceSetRequest;
import net.reluxa.myfarm.rest.level.LevelIncreaseStartRequest;
import net.reluxa.myfarm.rest.resource.container.TransferInsufficientInputException;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class LevelRestConsumerImpl extends AbstractRestConsumer implements LevelRestConsumer {
    public LevelRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<Response<LevelHolderDto>> find(@NotNull UUID id) {
        return client().get()
            .uri("/level/find/id/{id}", id)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponse<LevelHolderDto>> startIncrease(@NotNull UUID id, @NotNull LevelIncreaseStartRequest request) {
        return client().post()
            .uri("/level/find/id/{id}/increase", id)
            .bodyValue(request)
            .retrieve()
            .onStatus(
                HttpStatus.EXPECTATION_FAILED::equals,
                response -> error(TransferInsufficientInputException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<LevelHolderDto>> setIncreaseDuration(@NotNull UUID id, long duration) {
        return client().post()
            .uri("/level/find/id/{id}/increase/duration", id)
            .bodyValue(duration)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<LevelHolderDto>> setIncreaseRunStatus(@NotNull UUID id, boolean running) {
        return client().post()
            .uri("/level/find/id/{id}/increase/status", id)
            .bodyValue(running)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<LevelHolderDto>> finishIncrease(@NotNull UUID id) {
        return client().post()
            .uri("/level/find/id/{id}/increase/finish", id)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<LevelHolderDto>> setExperience(@NotNull UUID holderId, @NotNull ExperienceSetRequest request) {
        return client().post()
            .uri("/level/find/id/{id}/experience", holderId)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }
}
