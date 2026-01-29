package net.reluxa.myfarm.rest.server.profile.service;

import lombok.Getter;
import net.maybemc.meybee.api.json.Config;
import net.maybemc.meybee.api.json.DefaultConfig;
import net.reluxa.myfarm.resource.ResourceAmountDto;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;

import java.util.List;

/**
 * @author Nico_ND1
 */
@Config(filePath = "*/default-profile")
@Getter
public class DefaultProfileConfig implements DefaultConfig {
    private String name;
    private ResourceStakeDto defaultContainerStake;

    @Override
    public void setDefaultValues() {
        this.name = "My Profile";
        this.defaultContainerStake = ResourceStakeDto.builder()
            .output(List.of(ResourceAmountDto.of(ResourceDto.of("money"), 50)))
            .build();
    }
}
