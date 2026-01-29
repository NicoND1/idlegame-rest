package net.reluxa.myfarm.rest.client.booster;

import net.reluxa.myfarm.booster.BoosterDto;
import net.reluxa.myfarm.rest.booster.CreateBoosterRequest;
import net.reluxa.myfarm.rest.booster.ProlongBoosterRequest;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class BoosterRestConsumerImpl extends AbstractRestConsumer implements BoosterRestConsumer {
    public BoosterRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponseDto<BoosterDto>> create(@NotNull UUID profileId, @NotNull CreateBoosterRequest request) {
        return client().post()
            .uri("/profile/find/id/{profileId}/booster", profileId)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Flux<BoosterDto> findByProfile(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/booster", profileId)
            .retrieve()
            .bodyToFlux(BoosterDto.class);
    }

    @Override
    public @NotNull Mono<ProfileAndResourceTransferResponseDto<BoosterDto>> prolong(@NotNull UUID boosterId, @NotNull ProlongBoosterRequest request) {
        return client().post()
            .uri("/booster/id/{boosterId}/prolong", boosterId)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Void> finish(@NotNull UUID boosterId) {
        return client().post()
            .uri("/booster/id/{boosterId}/finish", boosterId)
            .retrieve()
            .bodyToMono(Void.class);
    }

    @Override
    public @NotNull Mono<BoosterDto> setDuration(@NotNull UUID boosterId, long duration) {
        return client().post()
            .uri("/booster/id/{boosterId}/set-duration", boosterId)
            .bodyValue(duration)
            .retrieve()
            .bodyToMono(BoosterDto.class);
    }
}
