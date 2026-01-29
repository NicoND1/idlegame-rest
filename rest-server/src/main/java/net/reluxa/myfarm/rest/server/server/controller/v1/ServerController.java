package net.reluxa.myfarm.rest.server.server.controller.v1;

import net.reluxa.myfarm.rest.ping.ServerPing;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.server.service.ServerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping(DefaultMapping.V1 + "/server")
public class ServerController {
    private final ServerService serverService;

    @Autowired
    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    @PostMapping("/{id}/ping")
    public void ping(
        @PathVariable("id") UUID id,
        @RequestBody ServerPing ping
    ) {
        this.serverService.ping(id, ping);
    }

    @DeleteMapping("/{id}")
    public void invalidate(@PathVariable UUID id) {
        this.serverService.invalidate(id);
    }
}
