package net.reluxa.myfarm.rest.server.test.resource.offer;

import net.reluxa.myfarm.resource.ResourceAmountDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferConsumeRequest;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.offer.service.ResourceOfferRestrictionService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import net.reluxa.myfarm.rest.server.test.profile.ProfileEntityProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class ResourceOfferRestrictionServiceTest extends ProfileEntityProvider {

    private final ResourceOfferRestrictionService restrictionService;

    @Autowired
    public ResourceOfferRestrictionServiceTest(ResourceOfferRestrictionService restrictionService) {
        this.restrictionService = restrictionService;
    }

    @Test
    public void test() {
        ProfileEntity profile = getProfile();
        ResourceContainerEntity storage = profile.getStorage();
        // TODO
    }
}
