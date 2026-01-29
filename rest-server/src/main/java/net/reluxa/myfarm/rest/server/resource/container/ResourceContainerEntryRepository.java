package net.reluxa.myfarm.rest.server.resource.container;

import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceContainerEntryRepository extends JpaRepository<ResourceContainerEntryEntity, UUID> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM ResourceContainerEntity c JOIN c.entries e " +
        "WHERE c.id = :containerId " +
        "AND e.resource.id IN :resourceIds"
    )
    List<ResourceContainerEntryEntity> findByContainerAndResourcesLocked(
        @Param("containerId") UUID containerId,
        @Param("resourceIds") Collection<UUID> resourceIds
    );
}
