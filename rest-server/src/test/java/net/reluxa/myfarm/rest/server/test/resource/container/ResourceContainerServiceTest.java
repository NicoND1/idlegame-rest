package net.reluxa.myfarm.rest.server.test.resource.container;

import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class ResourceContainerServiceTest {
    private final ResourceContainerService resourceContainerService;

    @Autowired
    public ResourceContainerServiceTest(ResourceContainerService resourceContainerService) {
        this.resourceContainerService = resourceContainerService;
    }

    @Test
    public void create() {
        ResourceContainerEntity resourceContainerEntity = this.resourceContainerService.create();
        Assertions.assertNotNull(resourceContainerEntity);
        Assertions.assertNotNull(resourceContainerEntity.getId());

        Assertions.assertTrue(this.resourceContainerService.find(resourceContainerEntity.getId()).isPresent());
    }
}
