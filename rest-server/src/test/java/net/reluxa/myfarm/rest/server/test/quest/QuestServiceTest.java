package net.reluxa.myfarm.rest.server.test.quest;

import jakarta.validation.constraints.NotNull;
import net.reluxa.myfarm.quest.QuestProgressDto;
import net.reluxa.myfarm.quest.QuestType;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileEntity;
import net.reluxa.myfarm.rest.server.quest.service.QuestFindService;
import net.reluxa.myfarm.rest.server.quest.service.QuestService;
import net.reluxa.myfarm.rest.server.test.profile.ProfileEntityProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * @author Nico_ND1
 */
@SpringBootTest
public class QuestServiceTest extends ProfileEntityProvider {
    @Autowired
    private QuestFindService questFindService;

    @Autowired
    private QuestService questService;

    @Test
    public void create() {
        ProfileEntity profile = getProfile();
        assertNotNull(profile.getId());

        QuestProfileEntity questProfile = this.questFindService.findByProfile(profile.getId());
        assertNotNull(questProfile);
        assertNotNull(questProfile.getId());

        QuestEntity quest = this.questService.create(profile.getId(), createRequest());
        assertNotNull(quest);
        assertNotNull(quest.getId());

        assertNotNull(quest.getProgress());
        assertFalse(quest.getProgress().isEmpty());
    }

    private @NotNull QuestCreateRequest createRequest() {
        return new QuestCreateRequest(
            "Test",
            QuestType.TUTORIAL,
            null,
            List.of(
                QuestProgressDto.builder().key("test-1").targetValue(69).build()
            ),
            ResourceStakeDto.empty(),
            null
        );
    }
}
