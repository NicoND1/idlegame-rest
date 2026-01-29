package net.reluxa.myfarm.rest.resource.container;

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
public class TransferInsufficientInputException extends RuntimeException {
    private UUID containerId;
}
