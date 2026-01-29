package net.reluxa.myfarm.rest.server.test.quest.template.helper;

import net.reluxa.myfarm.quest.helper.QuestHelperContextDto;
import net.reluxa.myfarm.quest.helper.QuestHelperType;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperContextEntity;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.service.QuestHelperContextService;
import net.reluxa.myfarm.rest.server.quest.helper.service.QuestHelperTypeDefinitionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class QuestHelperContextServiceTest {

    @Autowired
    private QuestHelperContextService questHelperContextService;
    @Autowired
    private QuestHelperTypeDefinitionService questHelperTypeDefinitionService;

    @Test
    public void testQuestHelperContextService() {
        QuestHelperTypeDefinitionDto questHelperTypeDefinition = QuestHelperTypeDefinitionDto.builder()
            .typeName(QuestHelperType.BOSSBAR)
            .messageKey(true)
            .targetRegionName(false)
            .build();

        QuestHelperTypeDefinitionEntity createdHelperType = questHelperTypeDefinitionService.createQuestHelperTypeDefinition(questHelperTypeDefinition);
        assertNotNull(createdHelperType.getId());

        QuestHelperContextDto questHelperContext = QuestHelperContextDto.builder()
            .helperType(QuestHelperTypeDefinitionDto.of(createdHelperType))
            .messageKey("test-message")
            .targetRegionName("test_region")
            .build();

        QuestHelperContextEntity created = questHelperContextService.createQuestHelperContext(questHelperContext);
        assertNotNull(created.getId());

        QuestHelperContextEntity found = questHelperContextService.getQuestHelperContextById(created.getId());
        assertNotNull(found);

        questHelperContextService.deleteQuestHelperContext(created.getId());
        assertThrows(EntityNotFoundException.class, () -> {
            questHelperContextService.getQuestHelperContextById(created.getId());
        });
    }
}
