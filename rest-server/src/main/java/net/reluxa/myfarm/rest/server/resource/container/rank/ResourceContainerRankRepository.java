package net.reluxa.myfarm.rest.server.resource.container.rank;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerRankRepository extends JpaRepository<ResourceContainerRankEntity, UUID> {
    Optional<ResourceContainerRankEntity> findByResourceContainerIdAndResourceId(UUID resourceContainerId, UUID resourceId);
}
