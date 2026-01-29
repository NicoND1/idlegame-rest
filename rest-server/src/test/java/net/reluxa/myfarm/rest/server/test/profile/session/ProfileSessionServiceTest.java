package net.reluxa.myfarm.rest.server.test.profile.session;

import jakarta.validation.constraints.NotNull;
import net.reluxa.myfarm.profile.session.ProfileSession;
import net.reluxa.myfarm.profile.session.ProfileSessionOwner;
import net.reluxa.myfarm.profile.session.ProfileSessionOwnerDto;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionAlreadyLoadedException;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileCreateService;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionEntity;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionOwnerEntity;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionFindService;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionService;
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
public class ProfileSessionServiceTest {
    private static final UUID PROFILE_OWNER = UUID.randomUUID();
    private static final ProfileSessionOwner PROFILE_SESSION_OWNER = ProfileSessionOwnerDto.builder()
        .serviceName("Test-1")
        .serviceId(UUID.randomUUID())
        .build();

    private final ProfileService profileService;
    private final ProfileCreateService profileCreateService;
    private final ProfileSessionFindService sessionFindService;
    private final ProfileSessionService sessionService;

    @Autowired
    public ProfileSessionServiceTest(ProfileService profileService, ProfileCreateService profileCreateService, ProfileSessionFindService sessionFindService, ProfileSessionService sessionService) {
        this.profileService = profileService;
        this.profileCreateService = profileCreateService;
        this.sessionFindService = sessionFindService;
        this.sessionService = sessionService;
    }

    //@Test
    public void create() {
        ProfileEntity profile = this.profileCreateService.create(PROFILE_OWNER);
        Assertions.assertNotNull(profile);
        Assertions.assertNotNull(profile.getId());

        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).isEmpty());

        ProfileSessionEntity profileSession = this.sessionService.create(profile.getId(), PROFILE_OWNER);
        Assertions.assertNotNull(profileSession);
        Assertions.assertNotNull(profileSession.getId());

        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).isPresent());

        this.sessionService.delete(profileSession.getId(), null);
        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).isEmpty());
    }

    //@Test
    public void createAndFinishLoad() {
        ProfileEntity profile = this.profileService.findForOwner(PROFILE_OWNER).getFirst();
        Assertions.assertNotNull(profile);
        Assertions.assertNotNull(profile.getId());

        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).isEmpty());

        ProfileSessionEntity profileSession = this.sessionService.create(profile.getId(), PROFILE_OWNER);
        Assertions.assertNotNull(profileSession);
        Assertions.assertNotNull(profileSession.getId());

        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).isPresent());

        this.sessionService.finishLoad(profileSession.getId());
        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).stream().allMatch(ProfileSession::isLoaded));
        Assertions.assertTrue(this.sessionFindService.find(profileSession.getId()).stream().allMatch(ProfileSession::isLoaded));
        Assertions.assertThrows(ProfileSessionAlreadyLoadedException.class, () -> this.sessionService.finishLoad(profileSession.getId()));

        this.sessionService.claim(profileSession.getId(), PROFILE_SESSION_OWNER);
        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).stream().allMatch(this::isOwnerSimilar));
        Assertions.assertTrue(this.sessionFindService.find(profileSession.getId()).stream().allMatch(this::isOwnerSimilar));

        this.sessionService.delete(profileSession.getId(), null);
        Assertions.assertTrue(this.sessionFindService.findActive(profile.getId()).isEmpty());
        Assertions.assertTrue(this.sessionFindService.find(profileSession.getId()).stream().allMatch(ProfileSession::isDeleted));
        Assertions.assertTrue(this.sessionFindService.find(profileSession.getId()).stream().allMatch(session -> session.getTimeDeleted() != null));
    }

    private boolean isOwnerSimilar(@NotNull ProfileSessionEntity session) {
        ProfileSessionOwnerEntity owner = session.getOwner();
        if (owner == null) {
            return false;
        }
        return owner.getServiceName().equals(PROFILE_SESSION_OWNER.getServiceName()) && owner.getServiceId().equals(PROFILE_SESSION_OWNER.getServiceId());
    }
}
