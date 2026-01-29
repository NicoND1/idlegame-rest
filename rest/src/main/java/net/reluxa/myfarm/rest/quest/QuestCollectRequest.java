package net.reluxa.myfarm.rest.quest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.resource.ResourceStakeDto;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestCollectRequest {
    private boolean delete;

    // a required stake must be transferred completely before collecting
    private ResourceStakeDto requiredStake;
    private UUID requiredStakeContainerId;
}
