package net.reluxa.myfarm.rest.client.level;

import net.reluxa.myfarm.level.LevelHolderDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.level.ExperienceSetRequest;
import net.reluxa.myfarm.rest.level.LevelIncreaseStartRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface LevelRestConsumer extends RestConsumer {
    @NotNull Mono<Response<LevelHolderDto>> find(@NotNull UUID id);

    @NotNull Mono<ProfileAndResourceTransferResponse<LevelHolderDto>> startIncrease(@NotNull UUID id, @NotNull LevelIncreaseStartRequest request);

    @NotNull Mono<Response<LevelHolderDto>> setIncreaseDuration(@NotNull UUID id, long duration);

    @NotNull Mono<Response<LevelHolderDto>> setIncreaseRunStatus(@NotNull UUID id, boolean running);

    @NotNull Mono<Response<LevelHolderDto>> finishIncrease(@NotNull UUID id);

    @NotNull Mono<Response<LevelHolderDto>> setExperience(@NotNull UUID holderId, @NotNull ExperienceSetRequest request);
}
