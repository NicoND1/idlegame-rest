package net.reluxa.myfarm.rest.resource.factory.production;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.position.PositionDto;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateResourceProductionBulkRequest {
    private UUID profileId;
    private String name;
    private String producerName;
    private List<UUID> preferredContainerIds;
    private List<BulkEntry> entries;

    public @NotNull ResourceStakeDto combineStakeInputs() {
        ResourceStakeDto combinedStake = ResourceStakeDto.builder().input(new ArrayList<>()).build();

        for (BulkEntry entry : this.entries) {
            if (entry.stake == null) continue;

            for (ResourceAmount resourceAmount : entry.stake.getInput()) {
                combinedStake.addOrMergeInput(resourceAmount);
            }
        }

        return combinedStake;
    }

    @Data
    public static class BulkEntry {
        private Double expReward;
        private Long duration;
        private ResourceStakeDto stake;
        private PositionDto position;
    }
}
