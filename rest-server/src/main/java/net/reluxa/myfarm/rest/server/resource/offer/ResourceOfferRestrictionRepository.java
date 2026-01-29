package net.reluxa.myfarm.rest.server.resource.offer;

import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceOfferRestrictionRepository extends JpaRepository<ResourceOfferRestrictionEntity, UUID> {
    Collection<ResourceOfferRestrictionEntity> findAllByProfile_Id(UUID profileId);

    Optional<ResourceOfferRestrictionEntity> findByProfile_IdAndResource(UUID profileId, ResourceEntity resource);
}
