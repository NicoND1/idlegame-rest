package net.reluxa.myfarm.rest.resource.offer;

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
public class ResourceOfferConsumeRequest {
    private UUID profileId;
    private UUID containerId;
    private ResourceStakeDto stake;
    private boolean failInsufficientInput;
    private long expiry;
    private int maxUses;
}
