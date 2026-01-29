package net.reluxa.myfarm.rest.server.resource.service;

import net.reluxa.myfarm.resource.Resource;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceService {
    @NotNull List<ResourceDto> all();

    @NotNull ResourceEntity find(@NotNull UUID id);

    @NotNull ResourceEntity find(@NotNull String name);

    @NotNull ResourceEntity find(@NotNull Resource resource);
}
