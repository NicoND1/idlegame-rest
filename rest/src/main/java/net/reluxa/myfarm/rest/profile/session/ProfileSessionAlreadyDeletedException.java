package net.reluxa.myfarm.rest.profile.session;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ProfileSessionAlreadyDeletedException extends RuntimeException {
    private UUID sessionId;
}
