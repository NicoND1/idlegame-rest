package net.reluxa.myfarm.rest.server.position;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface PositionRepository extends JpaRepository<PositionEntity, UUID> {
}
