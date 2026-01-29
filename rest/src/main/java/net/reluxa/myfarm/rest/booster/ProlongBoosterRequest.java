package net.reluxa.myfarm.rest.booster;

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
public class ProlongBoosterRequest {
    private long durationAddition;
    private ResourceStakeDto requiredStake;
    private UUID requiredStakeContainerId;
}
