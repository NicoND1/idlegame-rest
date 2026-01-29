package net.reluxa.myfarm.rest.client.profile;

import net.reluxa.myfarm.profile.ProfileDto;
import net.reluxa.myfarm.profile.session.ProfileSessionDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileRestConsumer extends RestConsumer {
    @NotNull Flux<ProfileDto> findForOwner(@NotNull UUID owner);

    @NotNull Mono<Response<ProfileDto>> findById(@NotNull UUID profileId);

    @NotNull Mono<Response<ProfileDto>> create(@NotNull UUID owner);

    @NotNull Mono<Response<ProfileDto>> rename(@NotNull UUID profileId, @NotNull String name);

    @NotNull Mono<Void> delete(@NotNull UUID profileId);

    @NotNull Mono<Response<ProfileSessionDto>> findActiveSession(@NotNull UUID profileId);

    @NotNull Flux<ProfileSessionDto> findSessions(@NotNull UUID profileId);
}
