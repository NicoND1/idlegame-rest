package net.reluxa.myfarm.rest.server.test.level;

import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.level.service.LevelIncreaseService;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import net.reluxa.myfarm.rest.server.test.profile.ProfileEntityProvider;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class LevelIncreaseServiceTest extends ProfileEntityProvider {
    private static final long DURATION = 1000L;

    private final LevelHolderService levelHolderService;
    private final LevelIncreaseService levelIncreaseService;

    @Autowired
    public LevelIncreaseServiceTest(LevelHolderService levelHolderService, LevelIncreaseService levelIncreaseService) {
        this.levelHolderService = levelHolderService;
        this.levelIncreaseService = levelIncreaseService;
    }

    @Test
    @Order(0)
    public void start() {
        ProfileEntity profile = getProfile();
        UUID levelHolderId = profile.getLevelHolder().getId();
        assert levelHolderId != null;

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId).isPresent());

        this.levelIncreaseService.startIncrease(levelHolderId, DURATION);

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId)
            .filter(entity -> entity.getIncrease() != null && entity.getIncrease().getInitialDuration() == DURATION)
            .isPresent()
        );
    }

    @Test
    @Order(1)
    public void setRunning() {
        ProfileEntity profile = getProfile();
        UUID levelHolderId = profile.getLevelHolder().getId();
        assert levelHolderId != null;

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId)
            .filter(entity -> entity.getIncrease() == null)
            .isPresent()
        );

        this.levelIncreaseService.startIncrease(levelHolderId, DURATION);
        this.levelIncreaseService.setIncreaseRunStatus(levelHolderId, false);

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId)
            .filter(entity -> entity.getIncrease() != null && entity.getIncrease().getInitialDuration() == DURATION)
            .isPresent()
        );
    }

    @Test
    @Order(2)
    public void finish() {
        ProfileEntity profile = getProfile();
        UUID levelHolderId = profile.getLevelHolder().getId();
        assert levelHolderId != null;

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId)
            .filter(entity -> entity.getIncrease() == null)
            .isPresent()
        );

        this.levelIncreaseService.startIncrease(levelHolderId, DURATION);

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId)
            .filter(entity -> entity.getIncrease() != null)
            .isPresent()
        );

        this.levelIncreaseService.finishIncrease(levelHolderId);

        Assertions.assertTrue(this.levelHolderService.find(levelHolderId)
            .filter(entity -> entity.getIncrease() == null)
            .isPresent()
        );
    }
}
