package net.reluxa.myfarm.rest.client.profile.session;

import net.reluxa.myfarm.profile.session.ProfileSessionDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionAlreadyDeletedException;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionAlreadyLoadedException;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionCreateRequest;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionNotAvailableException;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ProfileSessionRestConsumerImpl extends AbstractRestConsumer implements ProfileSessionRestConsumer {
    public ProfileSessionRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<Response<ProfileSessionDto>> create(@NotNull UUID profileId, @NotNull UUID member) {
        return client().post()
            .uri("/profile/session/create")
            .bodyValue(new ProfileSessionCreateRequest(profileId, member))
            .retrieve()
            .onStatus(
                HttpStatus.INSUFFICIENT_STORAGE::equals,
                response -> error(ProfileSessionNotAvailableException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<Void>> finishLoad(@NotNull UUID sessionId) {
        return client().post()
            .uri("/profile/session/find/id/{id}/finish-load", sessionId)
            .retrieve()
            .onStatus(
                HttpStatus.CONFLICT::equals,
                response -> error(ProfileSessionAlreadyLoadedException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<Void>> delete(@NotNull UUID sessionId, @Nullable Integer endTick) {
        return client().delete()
            .uri("/profile/session/find/id/{id}", sessionId)
            .header("endTick", endTick == null ? "" : endTick.toString())
            .retrieve()
            .onStatus(
                HttpStatus.CONFLICT::equals,
                response -> error(ProfileSessionAlreadyDeletedException.class)
            )
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ProfileSessionDto>> find(@NotNull UUID sessionId) {
        return client().get()
            .uri("/profile/session/find/id/{id}", sessionId)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Void> workQueue() {
        return client().post()
            .uri("/profile/session/queue/work")
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }
}
