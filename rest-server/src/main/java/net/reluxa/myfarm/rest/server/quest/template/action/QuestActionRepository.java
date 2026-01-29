package net.reluxa.myfarm.rest.server.quest.template.action;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestActionRepository extends JpaRepository<QuestActionEntity, UUID> {
}
