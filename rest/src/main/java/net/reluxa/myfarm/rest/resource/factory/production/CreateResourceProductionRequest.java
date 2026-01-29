package net.reluxa.myfarm.rest.resource.factory.production;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.position.PositionDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateResourceProductionRequest {
    private UUID profileId;
    private String name;
    private String producerName;
    private Double expReward;
    private List<UUID> preferredContainerIds;
    private Long duration;
    private ResourceStakeDto stake;
    private PositionDto position;
}
