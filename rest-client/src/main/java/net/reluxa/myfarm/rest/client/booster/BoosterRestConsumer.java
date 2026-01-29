package net.reluxa.myfarm.rest.client.booster;

import net.reluxa.myfarm.booster.BoosterDto;
import net.reluxa.myfarm.rest.booster.CreateBoosterRequest;
import net.reluxa.myfarm.rest.booster.ProlongBoosterRequest;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface BoosterRestConsumer extends RestConsumer {
    @NotNull Mono<ProfileAndResourceTransferResponseDto<BoosterDto>> create(
        @NotNull UUID profileId,
        @NotNull CreateBoosterRequest request
    );

    @NotNull Flux<BoosterDto> findByProfile(@NotNull UUID profileId);

    @NotNull Mono<ProfileAndResourceTransferResponseDto<BoosterDto>> prolong(
        @NotNull UUID boosterId,
        @NotNull ProlongBoosterRequest request
    );

    @NotNull Mono<Void> finish(@NotNull UUID boosterId);

    @NotNull Mono<BoosterDto> setDuration(@NotNull UUID boosterId, long duration);
}
