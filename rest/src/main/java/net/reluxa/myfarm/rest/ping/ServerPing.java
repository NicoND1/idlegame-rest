package net.reluxa.myfarm.rest.ping;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServerPing {
    private String name;
    private boolean shuttingDown;
    private List<SessionPing> sessionPings;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class SessionPing {
        private UUID sessionId;
        private int lastTick;
    }
}
