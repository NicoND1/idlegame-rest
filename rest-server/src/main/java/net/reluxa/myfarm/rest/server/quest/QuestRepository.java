package net.reluxa.myfarm.rest.server.quest;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QuestRepository extends JpaRepository<QuestEntity, UUID> {
}
