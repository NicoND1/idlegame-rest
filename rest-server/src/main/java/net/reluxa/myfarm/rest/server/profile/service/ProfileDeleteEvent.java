package net.reluxa.myfarm.rest.server.profile.service;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.ApplicationEvent;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Getter
public class ProfileDeleteEvent extends ApplicationEvent {
    private final UUID profileId;

    public ProfileDeleteEvent(@NotNull UUID profileId) {
        super(profileId);
        this.profileId = profileId;
    }
}
