package net.reluxa.myfarm.rest.server.quest.template;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestTemplateRepository extends JpaRepository<QuestTemplateEntity, UUID> {
}
