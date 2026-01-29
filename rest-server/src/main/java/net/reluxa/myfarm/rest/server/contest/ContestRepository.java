package net.reluxa.myfarm.rest.server.contest;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ContestRepository extends JpaRepository<ContestEntity, UUID> {
    @Query("SELECT c FROM ContestEntity c WHERE c.state != 'FINISHED'")
    @NotNull Optional<ContestEntity> findActive();
}
