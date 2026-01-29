package net.reluxa.myfarm.rest.server.resource.container.rank.controller.v1;

import net.reluxa.myfarm.resource.container.rank.ResourceContainerRankDto;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.resource.container.rank.service.ResourceContainerRankService;
import net.reluxa.myfarm.rest.server.resource.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping(DefaultMapping.V1)
public class ResourceContainerRankController {
    private final ResourceContainerRankService rankService;
    private final ResourceService resourceService;

    @Autowired
    public ResourceContainerRankController(ResourceContainerRankService rankService, ResourceService resourceService) {
        this.rankService = rankService;
        this.resourceService = resourceService;
    }

    @GetMapping("/resource/container/find/id/{id}/rank/{resource}")
    public ResponseEntity<ResourceContainerRankDto> getRank(
        @PathVariable UUID id,
        @PathVariable String resource
    ) {
        UUID resourceId;
        if (resource.length() == 36) { // uuid
            resourceId = UUID.fromString(resource);
        } else {
            resourceId = this.resourceService.find(resource).getId();
            assert resourceId != null;
        }


        return this.rankService.find(id, resourceId)
            .map(rank -> ResponseEntity.ok(ResourceContainerRankDto.of(rank)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
