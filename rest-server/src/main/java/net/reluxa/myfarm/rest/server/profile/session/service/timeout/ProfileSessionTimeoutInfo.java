package net.reluxa.myfarm.rest.server.profile.session.service.timeout;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;

/**
 * @author Nico_ND1
 */
@Getter
public class ProfileSessionTimeoutInfo {
    private long lastPing;
    private Integer lastTick;

    public ProfileSessionTimeoutInfo() {
        this.lastPing = System.currentTimeMillis();
        this.lastTick = null;
    }

    public void receivePing(int lastTick) {
        this.lastPing = System.currentTimeMillis();
        this.lastTick = lastTick;
    }

    public boolean hasTimedOut(@NotNull Duration timeoutDuration) {
        long timeout = timeoutDuration.toMillis();
        return System.currentTimeMillis() - this.lastPing > timeout;
    }
}
