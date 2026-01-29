package net.reluxa.myfarm.rest.server.profile.session.service.timeout;

import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import org.springframework.context.ApplicationEvent;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Getter
public class ProfileSessionTimeoutEvent extends ApplicationEvent {
    private final UUID sessionId;
    private final Integer lastTick;

    public ProfileSessionTimeoutEvent(Object source, UUID sessionId, @Nullable Integer lastTick) {
        super(source);
        this.sessionId = sessionId;
        this.lastTick = lastTick;
    }
}
