package net.reluxa.myfarm.rest.client.actor.house;

import net.reluxa.myfarm.actor.house.HouseDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import org.jetbrains.annotations.NotNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public class HouseRestConsumerImpl extends AbstractRestConsumer implements HouseRestConsumer {
    public HouseRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<HouseDto> create(@NotNull UUID profileId, @NotNull String name) {
        return client().post()
            .uri("/profile/find/id/{profileId}/houses/{name}", profileId, name)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Flux<HouseDto> find(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/houses", profileId)
            .retrieve()
            .bodyToFlux(new ParameterizedTypeReference<>() {
            });
    }
}
