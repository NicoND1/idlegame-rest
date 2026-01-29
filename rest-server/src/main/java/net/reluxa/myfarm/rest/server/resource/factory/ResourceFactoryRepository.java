package net.reluxa.myfarm.rest.server.resource.factory;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceFactoryRepository extends JpaRepository<ResourceFactoryEntity, UUID> {
    @NotNull Optional<ResourceFactoryEntity> findById(@NotNull UUID id);

    @NotNull Collection<ResourceFactoryEntity> findByProfile_Id(@NotNull UUID profileId);
}
