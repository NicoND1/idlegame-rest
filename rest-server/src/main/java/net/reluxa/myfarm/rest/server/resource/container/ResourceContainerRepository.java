package net.reluxa.myfarm.rest.server.resource.container;

import jakarta.persistence.LockModeType;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerRepository extends JpaRepository<ResourceContainerEntity, UUID> {
    @Lock(value = LockModeType.OPTIMISTIC)
    @NotNull Optional<ResourceContainerEntity> findById(@NotNull UUID id);
}
