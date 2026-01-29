package net.reluxa.myfarm.rest.server.test.resource;

import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryEntity;
import net.reluxa.myfarm.rest.server.resource.factory.service.ResourceFactoryService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import net.reluxa.myfarm.rest.server.test.profile.ProfileEntityProvider;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class ResourceFactoryServiceTest extends ProfileEntityProvider {
    private static final String NAME = "Test";
    private static final String OTHER_NAME = "Test (2)";

    private final ResourceFactoryService resourceFactoryService;

    @Autowired
    public ResourceFactoryServiceTest(ResourceFactoryService resourceFactoryService) {
        this.resourceFactoryService = resourceFactoryService;
    }

    @Test
    @Order(0)
    public void create() {
        ProfileEntity profile = getProfile();
        assert profile.getId() != null;

        ResourceFactoryEntity resourceFactoryEntity = this.resourceFactoryService.create(profile.getId(), NAME, null);
        Assertions.assertNotNull(resourceFactoryEntity);
        Assertions.assertNotNull(resourceFactoryEntity.getId());

        Assertions.assertEquals(profile.getId(), resourceFactoryEntity.getProfile().getId());
        Assertions.assertNotNull(resourceFactoryEntity.getLevelHolder().getId());
        Assertions.assertEquals(NAME, resourceFactoryEntity.getName());

        Assertions.assertTrue(this.resourceFactoryService.find(resourceFactoryEntity.getId()).isPresent());
        Assertions.assertEquals(resourceFactoryEntity.getId(), this.resourceFactoryService.find(resourceFactoryEntity.getId()).get().getId());
    }

    @Test
    @Order(1)
    public void findByProfile() {
        ProfileEntity profile = getProfile();
        assert profile.getId() != null;

        Collection<ResourceFactoryEntity> factoriesByProfile = this.resourceFactoryService.findByProfile(profile.getId());
        Assertions.assertEquals(0, factoriesByProfile.size());

        ResourceFactoryEntity resourceFactoryEntity = this.resourceFactoryService.create(profile.getId(), OTHER_NAME, null);
        Assertions.assertNotNull(resourceFactoryEntity);
        Assertions.assertNotNull(resourceFactoryEntity.getId());

        factoriesByProfile = this.resourceFactoryService.findByProfile(profile.getId());
        Assertions.assertEquals(1, factoriesByProfile.size());
    }
}
