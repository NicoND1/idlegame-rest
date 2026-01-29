package net.reluxa.myfarm.rest.server.resource.container.controller.v1;

import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import net.reluxa.myfarm.rest.response.ResourceTransferResponseDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping(DefaultMapping.V1)
public class ResourceContainerController {
    private final ResourceContainerEntryService containerEntryService;

    @Autowired
    public ResourceContainerController(ResourceContainerEntryService containerEntryService) {
        this.containerEntryService = containerEntryService;
    }

    @PostMapping("/resource/container/find/id/{id}/transfer")
    public ResponseEntity<Response<ResourceContainerTransferDto>> transfer(
        @PathVariable UUID id,
        @RequestBody ResourceStakeDto stake,
        @RequestParam boolean failInsufficientInput
    ) {
        ResourceContainerTransfer transfer = this.containerEntryService.transfer(id, ResourceStakeServer.of(stake), failInsufficientInput);
        ResourceContainerTransferDto transferDto = ResourceContainerTransferDto.of(transfer);
        return ResourceTransferResponseDto.of(transferDto, List.of(transferDto)).toOkResponse();
    }
}
