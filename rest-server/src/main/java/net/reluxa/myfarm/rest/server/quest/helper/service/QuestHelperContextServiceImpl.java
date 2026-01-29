package net.reluxa.myfarm.rest.server.quest.helper.service;

import net.reluxa.myfarm.quest.helper.QuestHelperContextDto;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperContextEntity;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperContextRepository;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class QuestHelperContextServiceImpl implements QuestHelperContextService {
    private final QuestHelperContextRepository questHelperContextRepository;
    private final QuestHelperTypeDefinitionRepository questHelperTypeDefinitionRepository;

    @Autowired
    public QuestHelperContextServiceImpl(QuestHelperContextRepository questHelperContextRepository, QuestHelperTypeDefinitionRepository questHelperTypeDefinitionRepository) {
        this.questHelperContextRepository = questHelperContextRepository;
        this.questHelperTypeDefinitionRepository = questHelperTypeDefinitionRepository;
    }

    @Override
    public @NotNull QuestHelperContextEntity createQuestHelperContext(@NotNull QuestHelperContextDto questHelperContext) {
        QuestHelperContextEntity entity = new QuestHelperContextEntity();
        apply(entity, questHelperContext);
        return this.questHelperContextRepository.save(entity);
    }

    @Override
    public @NotNull List<QuestHelperContextEntity> getAllQuestHelperContexts() {
        return questHelperContextRepository.findAll();
    }

    @Override
    public @NotNull QuestHelperContextEntity getQuestHelperContextById(@NotNull UUID id) {
        return questHelperContextRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public @NotNull QuestHelperContextEntity updateQuestHelperContext(@NotNull UUID id, @NotNull QuestHelperContextDto questHelperContext) {
        QuestHelperContextEntity entity = this.questHelperContextRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        apply(entity, questHelperContext);
        return this.questHelperContextRepository.save(entity);
    }

    @Override
    public void deleteQuestHelperContext(@NotNull UUID id) {
        questHelperContextRepository.deleteById(id);
    }

    private void apply(@NotNull QuestHelperContextEntity entity, @NotNull QuestHelperContextDto questHelperContext) {
        QuestHelperTypeDefinitionDto helperType = questHelperContext.getHelperType();
        QuestHelperTypeDefinitionEntity helperTypeEntity;
        if (helperType.getId() == null) {
            helperTypeEntity = new QuestHelperTypeDefinitionEntity();
            helperTypeEntity.setTypeName(helperType.getTypeName());
            helperTypeEntity.setMessageKey(helperType.isMessageKey());
            helperTypeEntity.setTargetRegionName(helperType.isTargetRegionName());
            helperTypeEntity = this.questHelperTypeDefinitionRepository.save(helperTypeEntity);
        } else {
            helperTypeEntity = this.questHelperTypeDefinitionRepository.findById(helperType.getId())
                .orElseThrow(EntityNotFoundException::new);
        }

        entity.setHelperType(helperTypeEntity);
        entity.setQuestActionId(entity.getQuestActionId());
        entity.setTargetRegionName(questHelperContext.getTargetRegionName());
        entity.setMessageKey(questHelperContext.getMessageKey());
    }
}
