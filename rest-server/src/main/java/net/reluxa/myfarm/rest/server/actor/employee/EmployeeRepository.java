package net.reluxa.myfarm.rest.server.actor.employee;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, UUID> {
    @NotNull Collection<EmployeeEntity> findByProfile_Id(@NotNull UUID profileId);
}
