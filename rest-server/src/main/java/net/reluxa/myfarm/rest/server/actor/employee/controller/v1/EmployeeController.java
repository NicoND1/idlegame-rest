package net.reluxa.myfarm.rest.server.actor.employee.controller.v1;

import net.reluxa.myfarm.actor.employee.EmployeeAttributes;
import net.reluxa.myfarm.actor.employee.EmployeeDto;
import net.reluxa.myfarm.actor.employee.EmployeeType;
import net.reluxa.myfarm.rest.server.actor.employee.service.EmployeeService;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping(DefaultMapping.V1)
public class EmployeeController {
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/profile/find/id/{profileId}/employees/{type}/{name}")
    public ResponseEntity<EmployeeDto> create(
        @PathVariable UUID profileId,
        @PathVariable EmployeeType type,
        @PathVariable String name,
        @RequestBody EmployeeAttributes attributes
    ) {
        return ResponseEntity.ok(EmployeeDto.of(this.employeeService.create(profileId, name, type, attributes)));
    }

    @GetMapping("/profile/find/id/{profileId}/employees")
    public ResponseEntity<List<EmployeeDto>> find(
        @PathVariable UUID profileId
    ) {
        return ResponseEntity.ok(this.employeeService.findByProfile(profileId)
            .stream()
            .map(EmployeeDto::of)
            .toList());
    }
}
