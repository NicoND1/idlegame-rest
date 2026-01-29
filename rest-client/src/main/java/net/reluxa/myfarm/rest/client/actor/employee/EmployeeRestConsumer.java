package net.reluxa.myfarm.rest.client.actor.employee;

import net.reluxa.myfarm.actor.employee.EmployeeAttributes;
import net.reluxa.myfarm.actor.employee.EmployeeDto;
import net.reluxa.myfarm.actor.employee.EmployeeType;
import net.reluxa.myfarm.rest.client.RestConsumer;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface EmployeeRestConsumer extends RestConsumer {
    @NotNull Mono<EmployeeDto> create(@NotNull UUID profileId, @NotNull String name, @NotNull EmployeeType type, @NotNull EmployeeAttributes attributes);

    @NotNull Flux<EmployeeDto> find(@NotNull UUID profileId);
}
