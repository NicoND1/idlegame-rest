package net.reluxa.myfarm.rest.server.quest.helper;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface QuestHelperTypeDefinitionRepository extends JpaRepository<QuestHelperTypeDefinitionEntity, UUID> {
}
