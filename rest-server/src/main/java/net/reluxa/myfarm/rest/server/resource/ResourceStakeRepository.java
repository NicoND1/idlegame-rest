package net.reluxa.myfarm.rest.server.resource;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceStakeRepository extends JpaRepository<ResourceStakeEntity, UUID> {
    @Query("SELECT rs FROM ResourceStakeEntity rs WHERE rs.items IS EMPTY")
    @NotNull Optional<ResourceStakeEntity> findFirstByItemsIsEmpty();
}
