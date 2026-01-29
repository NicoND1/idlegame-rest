package net.reluxa.myfarm.rest.client.quest;

import net.reluxa.myfarm.quest.QuestDto;
import net.reluxa.myfarm.quest.QuestProfileDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.quest.QuestCollectRequest;
import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.quest.QuestProfileUpdateRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressResponseDto;
import net.reluxa.myfarm.rest.response.ResponseDto;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class QuestRestConsumerImpl extends AbstractRestConsumer implements QuestRestConsumer {
    public QuestRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<QuestProfileDto> find(@NotNull UUID profileId) {
        return client()
            .get()
            .uri("/profile/find/id/{profileId}/quests", profileId)
            .retrieve()
            .bodyToMono(QuestProfileDto.class);
    }

    @Override
    public @NotNull Mono<QuestDto> create(@NotNull UUID profileId, @NotNull QuestCreateRequest createRequest) {
        return client()
            .post()
            .uri("/profile/find/id/{profileId}/quests", profileId)
            .bodyValue(createRequest)
            .retrieve()
            .bodyToMono(QuestDto.class);
    }

    @Override
    public @NotNull Mono<Void> delete(@NotNull UUID questId) {
        return client()
            .delete()
            .uri("/quest/find/id/{questId}", questId)
            .retrieve()
            .bodyToMono(Void.class);
    }

    @Override
    public @NotNull Mono<QuestProgressResponseDto<QuestDto>> progress(@NotNull UUID questId, @NotNull QuestProgressRequest progressRequest) {
        return client()
            .post()
            .uri("/quest/find/id/{questId}/progress", questId)
            .bodyValue(progressRequest)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<QuestProgressResponseDto<QuestDto>> collect(@NotNull UUID questId, @NotNull QuestCollectRequest collectRequest) {
        return client()
            .post()
            .uri("/quest/find/id/{questId}/collect", questId)
            .bodyValue(collectRequest)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<ResponseDto<QuestDto>> cancel(@NotNull UUID questId) {
        return client()
            .post()
            .uri("/quest/find/id/{questId}/cancel", questId)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Void> update(@NotNull UUID questProfileId, @NotNull QuestProfileUpdateRequest updateRequest) {
        return client()
            .put()
            .uri("/quest/profile/find/id/{questProfileId}", questProfileId)
            .bodyValue(updateRequest)
            .retrieve()
            .bodyToMono(Void.class);
    }
}
