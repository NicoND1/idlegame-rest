package net.reluxa.myfarm.rest.server.quest.template.service;

import net.reluxa.myfarm.quest.template.QuestTemplateDto;
import net.reluxa.myfarm.rest.server.quest.template.QuestTemplateEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface QuestTemplateService {
    @NotNull QuestTemplateEntity createQuestTemplate(@NotNull QuestTemplateDto questTemplate);

    @NotNull List<QuestTemplateEntity> getAllQuestTemplates();

    @NotNull QuestTemplateEntity getQuestTemplateById(UUID id);

    @NotNull QuestTemplateEntity updateQuestTemplate(UUID id, QuestTemplateDto questTemplate);

    void deleteQuestTemplate(@NotNull UUID id);
}
