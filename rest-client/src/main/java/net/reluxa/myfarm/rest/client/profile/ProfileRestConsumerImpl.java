package net.reluxa.myfarm.rest.client.profile;

import net.reluxa.myfarm.profile.ProfileDto;
import net.reluxa.myfarm.profile.session.ProfileSessionDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class ProfileRestConsumerImpl extends AbstractRestConsumer implements ProfileRestConsumer {
    public ProfileRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Flux<ProfileDto> findForOwner(@NotNull UUID owner) {
        return client().get()
            .uri("/profile/find/owner/{owner}", owner.toString())
            .retrieve()
            .bodyToFlux(ProfileDto.class);
    }

    @Override
    public @NotNull Mono<Response<ProfileDto>> findById(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}", profileId)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ProfileDto>> create(@NotNull UUID owner) {
        return client().post()
            .uri("/profile/create/{owner}", owner.toString())
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Response<ProfileDto>> rename(@NotNull UUID profileId, @NotNull String name) {
        return client().post()
            .uri("/profile/find/id/{profileId}/name", profileId)
            .bodyValue(name)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Mono<Void> delete(@NotNull UUID profileId) {
        return client().delete()
            .uri("/profile/find/id/{profileId}", profileId)
            .retrieve()
            .bodyToMono(Void.class);
    }

    @Override
    public @NotNull Mono<Response<ProfileSessionDto>> findActiveSession(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/session/active", profileId)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Flux<ProfileSessionDto> findSessions(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/session/active", profileId)
            .retrieve()
            .bodyToFlux(ProfileSessionDto.class);
    }
}
