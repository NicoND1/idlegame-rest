package net.reluxa.myfarm.rest.server.profile.session.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.profile.service.ProfileDeleteEvent;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * @author Nico_ND1
 */
@Component
@Log4j2
public class ProfileSessionDeleteListener implements ApplicationListener<ProfileDeleteEvent> {
    private final ProfileSessionService sessionService;
    private final ProfileSessionFindService sessionFindService;

    @Autowired
    public ProfileSessionDeleteListener(ProfileSessionService sessionService, ProfileSessionFindService sessionFindService) {
        this.sessionService = sessionService;
        this.sessionFindService = sessionFindService;
    }

    @Override
    public void onApplicationEvent(@NotNull ProfileDeleteEvent event) {
        this.sessionFindService.findActive(event.getProfileId()).ifPresentOrElse(session -> {
            log.debug("Profile with id {} has active session {}, deleting session before profile deletion", event.getProfileId(), session.getId());

            this.sessionService.delete(Objects.requireNonNull(session.getId()), null);
        }, () -> log.debug("Profile with id {} has no active session, profile can now be deleted", event.getProfileId()));
    }
}
