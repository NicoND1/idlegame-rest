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
public class CreateBoosterRequest {
    private String name;
    private String targetName;
    private double value;
    private long duration;
    private boolean running;
    private ResourceStakeDto requiredStake;
    private UUID requiredStakeContainerId;
}
