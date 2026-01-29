package net.reluxa.myfarm.rest.server.quest.template.condition;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface QuestConditionRepository extends JpaRepository<QuestConditionEntity, UUID> {
}
