package net.reluxa.myfarm.rest.server.test.quest.template.action;

import net.reluxa.myfarm.quest.template.QuestActionDto;
import net.reluxa.myfarm.quest.template.QuestActionType;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.template.action.QuestActionEntity;
import net.reluxa.myfarm.rest.server.quest.template.action.service.QuestActionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class QuestActionServiceTest {

    @Autowired
    private QuestActionService questActionService;

    @Test
    public void testQuestActionService() {
        QuestActionDto questAction = QuestActionDto.builder()
            .type(QuestActionType.GO_TO)
            .conditionData("Morkvarg")
            .conditionAmount(1)
            .build();

        QuestActionEntity created = questActionService.createQuestAction(questAction);
        assertNotNull(created.getId());

        QuestActionEntity found = questActionService.getQuestActionById(created.getId());
        assertNotNull(found);

        questActionService.deleteQuestAction(created.getId());
        assertThrows(EntityNotFoundException.class, () -> questActionService.getQuestActionById(created.getId()));
    }
}
