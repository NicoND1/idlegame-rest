package net.reluxa.myfarm.rest.server.configuration;

import jakarta.persistence.EntityNotFoundException;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionNotAvailableException;
import net.reluxa.myfarm.rest.resource.container.TransferInsufficientInputException;
import net.reluxa.myfarm.rest.resource.factory.production.ResourceProductionAlreadyFinishedException;
import net.reluxa.myfarm.rest.response.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Nico_ND1
 */
@RestControllerAdvice
public class ExceptionStatusHandler {
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Response<String>> handleEntityNotFoundException(EntityNotFoundException e) {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(TransferInsufficientInputException.class)
    public ResponseEntity<Response<String>> handleInsufficientInputException(TransferInsufficientInputException e) {
        return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).build();
    }

    @ExceptionHandler(ProfileSessionNotAvailableException.class)
    public ResponseEntity<Response<String>> handleProfileSessionNotAvailableException(ProfileSessionNotAvailableException e) {
        return ResponseEntity.status(HttpStatus.INSUFFICIENT_STORAGE).build();
    }

    @ExceptionHandler(ResourceProductionAlreadyFinishedException.class)
    public ResponseEntity<Response<String>> handleProductionAlreadyFinishedException(ResourceProductionAlreadyFinishedException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}
