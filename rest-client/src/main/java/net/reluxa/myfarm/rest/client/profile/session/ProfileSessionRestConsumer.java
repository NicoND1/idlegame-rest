package net.reluxa.myfarm.rest.client.profile.session;

import net.reluxa.myfarm.profile.session.ProfileSessionDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileSessionRestConsumer extends RestConsumer {
    @NotNull Mono<Response<ProfileSessionDto>> create(@NotNull UUID profileId, @NotNull UUID member);

    @NotNull Mono<Response<Void>> finishLoad(@NotNull UUID sessionId);

    @NotNull Mono<Response<Void>> delete(@NotNull UUID sessionId, @Nullable Integer endTick);

    @NotNull Mono<Response<ProfileSessionDto>> find(@NotNull UUID sessionId);

    @NotNull Mono<Void> workQueue();
}
