package net.reluxa.myfarm.rest.client.actor.house;

import net.reluxa.myfarm.actor.house.HouseDto;
import net.reluxa.myfarm.rest.client.RestConsumer;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface HouseRestConsumer extends RestConsumer {
    @NotNull Mono<HouseDto> create(@NotNull UUID profileId, @NotNull String name);

    @NotNull Flux<HouseDto> find(@NotNull UUID profileId);
}
