package net.reluxa.myfarm.rest.level;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.resource.ResourceStakeDto;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LevelIncreaseStartRequest {
    private UUID profileId;
    private List<UUID> preferredContainerIds;
    private Long duration;
    private ResourceStakeDto stake;
}
