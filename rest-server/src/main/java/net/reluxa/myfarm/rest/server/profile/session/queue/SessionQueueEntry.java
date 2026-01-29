package net.reluxa.myfarm.rest.server.profile.session.queue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionQueueEntry {
    private UUID playerId;
    private UUID sessionId;
    private int priority;
    private boolean expired;
}
