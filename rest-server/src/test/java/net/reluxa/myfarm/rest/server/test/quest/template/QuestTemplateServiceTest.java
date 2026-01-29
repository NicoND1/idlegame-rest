package net.reluxa.myfarm.rest.server.test.quest.template;

import net.reluxa.myfarm.quest.QuestType;
import net.reluxa.myfarm.quest.template.QuestTemplateDto;
import net.reluxa.myfarm.resource.ResourceAmountDto;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.template.QuestTemplateEntity;
import net.reluxa.myfarm.rest.server.quest.template.service.QuestTemplateService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(classes = TestRedisConfig.class)
public class QuestTemplateServiceTest {

    @Autowired
    private QuestTemplateService questTemplateService;

    @Test
    public void testQuestTemplateService() {
        QuestTemplateDto template = QuestTemplateDto.builder()
            .name("Test Template")
            .stake(ResourceStakeDto.ofSingleOutput(ResourceAmountDto.of(ResourceDto.of("wheat"), 10)))
            .questType(QuestType.TUTORIAL)
            .lifetime(Duration.ofHours(1))
            .expReward(100.0)
            .actions(List.of())
            .conditions(List.of())
            .helpers(List.of())
            .build();

        QuestTemplateEntity created = questTemplateService.createQuestTemplate(template);
        assertNotNull(created.getId());

        QuestTemplateEntity found = questTemplateService.getQuestTemplateById(created.getId());
        assertNotNull(found);

        questTemplateService.deleteQuestTemplate(created.getId());
        assertThrows(EntityNotFoundException.class, () -> {
            questTemplateService.getQuestTemplateById(created.getId());
        });
    }
}
