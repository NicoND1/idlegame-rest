package net.reluxa.myfarm.rest.server.quest.helper.service;

import lombok.RequiredArgsConstructor;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QuestHelperTypeDefinitionServiceImpl implements QuestHelperTypeDefinitionService {
    private final QuestHelperTypeDefinitionRepository questHelperTypeDefinitionRepository;

    @Override
    public @NotNull QuestHelperTypeDefinitionEntity createQuestHelperTypeDefinition(@NotNull QuestHelperTypeDefinitionDto questHelperTypeDefinition) {
        QuestHelperTypeDefinitionEntity entity = new QuestHelperTypeDefinitionEntity();
        apply(entity, questHelperTypeDefinition);
        return questHelperTypeDefinitionRepository.save(entity);
    }

    @Override
    public @NotNull List<QuestHelperTypeDefinitionEntity> getAllQuestHelperTypeDefinitions() {
        return questHelperTypeDefinitionRepository.findAll();
    }

    @Override
    public @NotNull QuestHelperTypeDefinitionEntity getQuestHelperTypeDefinitionById(@NotNull UUID id) {
        return questHelperTypeDefinitionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public @NotNull QuestHelperTypeDefinitionEntity updateQuestHelperTypeDefinition(@NotNull UUID id, @NotNull QuestHelperTypeDefinitionDto questHelperTypeDefinition) {
        QuestHelperTypeDefinitionEntity entity = this.questHelperTypeDefinitionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        apply(entity, questHelperTypeDefinition);
        return this.questHelperTypeDefinitionRepository.save(entity);
    }

    @Override
    public void deleteQuestHelperTypeDefinition(@NotNull UUID id) {
        questHelperTypeDefinitionRepository.deleteById(id);
    }

    private void apply(@NotNull QuestHelperTypeDefinitionEntity entity, @NotNull QuestHelperTypeDefinitionDto questHelperTypeDefinition) {
        entity.setTypeName(questHelperTypeDefinition.getTypeName());
        entity.setMessageKey(questHelperTypeDefinition.isMessageKey());
        entity.setTargetRegionName(questHelperTypeDefinition.isTargetRegionName());
    }
}
