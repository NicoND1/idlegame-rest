package net.reluxa.myfarm.rest.resource.factory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.resource.ResourceStakeDto;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResourceFactoryCreateRequest {
    private String name;
    private ResourceStakeDto stake;
    private Integer level;
}
