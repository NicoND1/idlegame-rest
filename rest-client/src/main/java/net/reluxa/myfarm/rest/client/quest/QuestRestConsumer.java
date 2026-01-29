package net.reluxa.myfarm.rest.client.quest;

import net.reluxa.myfarm.quest.QuestDto;
import net.reluxa.myfarm.quest.QuestProfileDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.quest.QuestCollectRequest;
import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.quest.QuestProfileUpdateRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressResponseDto;
import net.reluxa.myfarm.rest.response.ResponseDto;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QuestRestConsumer extends RestConsumer {
    @NotNull Mono<QuestProfileDto> find(@NotNull UUID profileId);

    @NotNull Mono<QuestDto> create(@NotNull UUID profileId, @NotNull QuestCreateRequest createRequest);

    @NotNull Mono<Void> delete(@NotNull UUID questId);

    @NotNull Mono<QuestProgressResponseDto<QuestDto>> progress(@NotNull UUID questId, @NotNull QuestProgressRequest progressRequest);

    @NotNull Mono<QuestProgressResponseDto<QuestDto>> collect(@NotNull UUID questId, @NotNull QuestCollectRequest collectRequest);

    @NotNull Mono<ResponseDto<QuestDto>> cancel(@NotNull UUID questId);

    @NotNull Mono<Void> update(@NotNull UUID questProfileId, @NotNull QuestProfileUpdateRequest updateRequest);
}
