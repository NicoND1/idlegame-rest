package net.reluxa.myfarm.rest.server.resource.controller.v1;

import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.rest.server.resource.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping("/api/v1/resource")
public class ResourceController {
    private final ResourceService resourceService;

    @Autowired
    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<String>> listAll() {
        return ResponseEntity.ok(this.resourceService.all().stream().map(ResourceDto::getName).toList());
    }
}
