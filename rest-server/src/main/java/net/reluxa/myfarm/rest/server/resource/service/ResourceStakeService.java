package net.reluxa.myfarm.rest.server.resource.service;

import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface ResourceStakeService {
    @NotNull ResourceStakeEntity create(@NotNull ResourceStake stake);

    @NotNull ResourceStakeEntity empty();
}
