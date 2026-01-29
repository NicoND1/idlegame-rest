package net.reluxa.myfarm.rest.server.actor.employee.service;

import net.reluxa.myfarm.actor.employee.EmployeeAttributes;
import net.reluxa.myfarm.actor.employee.EmployeeType;
import net.reluxa.myfarm.rest.server.actor.employee.EmployeeEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface EmployeeService {
    @NotNull EmployeeEntity create(
        @NotNull UUID profileId,
        @NotNull String name,
        @NotNull EmployeeType type,
        @NotNull EmployeeAttributes attributes
    );

    @NotNull Collection<EmployeeEntity> findByProfile(@NotNull UUID profileId);

    @NotNull Optional<EmployeeEntity> find(@NotNull UUID id);
}
