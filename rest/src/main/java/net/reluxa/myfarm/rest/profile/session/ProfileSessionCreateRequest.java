package net.reluxa.myfarm.rest.profile.session;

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
public class ProfileSessionCreateRequest {
    private UUID profileId;
    private UUID member;
}
