package net.reluxa.myfarm.rest.server.test.profile;

import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileCreateService;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class ProfileServiceTest extends ProfileEntityProvider {
    @Autowired
    private ProfileService profileService;

    @Autowired
    private ProfileCreateService profileCreateService;

    @Test
    public void create() {
        UUID owner = UUID.randomUUID();

        Assertions.assertTrue(this.profileService.findForOwner(owner).isEmpty());

        ProfileEntity profile = this.profileCreateService.create(owner);
        Assertions.assertNotNull(profile);

        Assertions.assertTrue(profile.getMembers().stream().allMatch(member -> member.getUniqueId().equals(owner)));
        Assertions.assertNotNull(profile.getId());
        Assertions.assertNotNull(profile.getLevelHolder());
        Assertions.assertNotNull(profile.getLevelHolder().getId());
        Assertions.assertFalse(profile.isDeleted());

        Assertions.assertEquals(1, this.profileService.findForOwner(owner).size());
        Assertions.assertTrue(this.profileService.findById(profile.getId()).isPresent());
    }
}
