package net.reluxa.myfarm.rest.client.actor.employee;

import net.reluxa.myfarm.actor.employee.EmployeeAttributes;
import net.reluxa.myfarm.actor.employee.EmployeeDto;
import net.reluxa.myfarm.actor.employee.EmployeeType;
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
public class EmployeeRestConsumerImpl extends AbstractRestConsumer implements EmployeeRestConsumer {
    public EmployeeRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Mono<EmployeeDto> create(@NotNull UUID profileId, @NotNull String name, @NotNull EmployeeType type, @NotNull EmployeeAttributes attributes) {
        return client().post()
            .uri("/profile/find/id/{profileId}/employees/{type}/{name}", profileId, type.name(), name)
            .bodyValue(attributes)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<>() {
            });
    }

    @Override
    public @NotNull Flux<EmployeeDto> find(@NotNull UUID profileId) {
        return client().get()
            .uri("/profile/find/id/{profileId}/employees", profileId)
            .retrieve()
            .bodyToFlux(new ParameterizedTypeReference<>() {
            });
    }
}
