package net.reluxa.myfarm.rest.server.quest.template.condition.service;

import net.reluxa.myfarm.quest.template.QuestConditionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.template.condition.QuestConditionEntity;
import net.reluxa.myfarm.rest.server.quest.template.condition.QuestConditionRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class QuestConditionServiceImpl implements QuestConditionService {
    private final QuestConditionRepository questConditionRepository;

    @Autowired
    public QuestConditionServiceImpl(QuestConditionRepository questConditionRepository) {
        this.questConditionRepository = questConditionRepository;
    }

    @Override
    public @NotNull QuestConditionEntity createQuestCondition(@NotNull QuestConditionDto questCondition) {
        QuestConditionEntity entity = new QuestConditionEntity();
        apply(entity, questCondition);
        return questConditionRepository.save(entity);
    }

    @Override
    public @NotNull List<QuestConditionEntity> getAllQuestConditions() {
        return questConditionRepository.findAll();
    }

    @Override
    public @NotNull QuestConditionEntity getQuestConditionById(UUID id) {
        return questConditionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public @NotNull QuestConditionEntity updateQuestCondition(UUID id, QuestConditionDto questCondition) {
        QuestConditionEntity entity = questConditionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        apply(entity, questCondition);
        return questConditionRepository.save(entity);
    }

    @Override
    public void deleteQuestCondition(@NotNull UUID id) {
        questConditionRepository.deleteById(id);
    }

    private void apply(@NotNull QuestConditionEntity entity, @NotNull QuestConditionDto dto) {
        entity.setConditionType(dto.getConditionType());
        entity.setName(dto.getName());
        entity.setConditionValue(dto.getConditionValue());
        entity.setConditionAmount(dto.getConditionAmount());
        entity.setLogicalOperator(dto.getLogicalOperator());
    }
}
