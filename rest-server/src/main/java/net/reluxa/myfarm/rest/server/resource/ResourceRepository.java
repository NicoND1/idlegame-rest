package net.reluxa.myfarm.rest.server.resource;

import net.reluxa.myfarm.resource.ResourceMetadata;
import org.hibernate.annotations.Filter;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceRepository extends JpaRepository<ResourceEntity, UUID> {
    @NotNull Optional<ResourceEntity> findFirstByNameEqualsAndMetadataIsNull(@NotNull String name);

    @NotNull Collection<ResourceEntity> findAllByMetadataIsNull();

    @Query("""
            SELECT r FROM ResourceEntity r
            JOIN FETCH r.metadata m
            WHERE r.name = :name
            AND (:#{#metadata.quality} IS NULL OR m.quality = :#{#metadata.quality})
            AND (:#{#metadata.weight} IS NULL OR m.weight = :#{#metadata.weight})
        """)
    @NotNull Optional<ResourceEntity> findWithMetadata(
        @NotNull String name,
        @NotNull @Param("metadata") ResourceMetadata metadata
    );
}
