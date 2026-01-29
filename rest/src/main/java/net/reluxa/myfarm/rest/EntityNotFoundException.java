package net.reluxa.myfarm.rest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Thrown if an entity from the rest server could not be found.
 *
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class EntityNotFoundException extends RuntimeException {
    private String entity;
}
