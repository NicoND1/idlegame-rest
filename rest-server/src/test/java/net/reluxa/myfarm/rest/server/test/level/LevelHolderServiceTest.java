package net.reluxa.myfarm.rest.server.test.level;

import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class LevelHolderServiceTest {
    private final LevelHolderService levelHolderService;

    @Autowired
    public LevelHolderServiceTest(LevelHolderService levelHolderService) {
        this.levelHolderService = levelHolderService;
    }

    @Test
    public void create() {
        LevelHolderEntity levelHolderEntity = this.levelHolderService.create();
        Assertions.assertNotNull(levelHolderEntity);
        Assertions.assertNotNull(levelHolderEntity.getId());

        Assertions.assertTrue(this.levelHolderService.find(levelHolderEntity.getId()).isPresent());
    }
}
