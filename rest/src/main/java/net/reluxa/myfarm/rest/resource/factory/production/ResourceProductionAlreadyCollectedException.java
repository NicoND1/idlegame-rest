package net.reluxa.myfarm.rest.resource.factory.production;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ResourceProductionAlreadyCollectedException extends RuntimeException {
    private UUID productionId;
}
