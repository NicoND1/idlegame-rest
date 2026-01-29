package net.reluxa.myfarm.rest.server.level;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface LevelIncreaseRepository extends JpaRepository<LevelIncreaseEntity, UUID> {
}
