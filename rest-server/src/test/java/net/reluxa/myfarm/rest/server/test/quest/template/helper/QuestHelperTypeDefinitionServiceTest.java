package net.reluxa.myfarm.rest.server.test.quest.template.helper;

import net.reluxa.myfarm.quest.helper.QuestHelperType;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.service.QuestHelperTypeDefinitionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class QuestHelperTypeDefinitionServiceTest {

    @Autowired
    private QuestHelperTypeDefinitionService questHelperTypeDefinitionService;

    @Test
    public void testQuestHelperTypeDefinitionService() {
        QuestHelperTypeDefinitionDto questHelperTypeDefinition = QuestHelperTypeDefinitionDto.builder()
            .typeName(QuestHelperType.BOSSBAR)
            .messageKey(true)
            .targetRegionName(false)
            .build();

        QuestHelperTypeDefinitionEntity created = questHelperTypeDefinitionService.createQuestHelperTypeDefinition(questHelperTypeDefinition);
        assertNotNull(created.getId());

        QuestHelperTypeDefinitionEntity found = questHelperTypeDefinitionService.getQuestHelperTypeDefinitionById(created.getId());
        assertNotNull(found);

        questHelperTypeDefinitionService.deleteQuestHelperTypeDefinition(created.getId());
        assertThrows(EntityNotFoundException.class, () -> {
            questHelperTypeDefinitionService.getQuestHelperTypeDefinitionById(created.getId());
        });
    }
}
