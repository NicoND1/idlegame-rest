package net.reluxa.myfarm.rest.server.resource.factory.production;

import jakarta.persistence.LockModeType;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceProductionRepository extends JpaRepository<ResourceProductionEntity, UUID> {
    @NotNull Optional<ResourceProductionEntity> findById(@NotNull UUID id);

    @Query("SELECT COUNT(p) > 0 FROM ResourceProductionEntity p WHERE p.factory.id = :factoryId AND p.running = true AND p.position.x = :x AND p.position.y = :y AND p.position.z = :z")
    boolean existsRunningAt(@Param("factoryId") UUID factoryId, @Param("x") double x, @Param("y") double y, @Param("z") double z);
}
