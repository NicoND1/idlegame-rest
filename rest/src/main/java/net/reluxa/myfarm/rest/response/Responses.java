package net.reluxa.myfarm.rest.response;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

/**
 * @author Nico_ND1
 */
public class Responses {
    public static <T> @NotNull ResponseEntity<Response<T>> success(@Nullable T value) {
        return new ResponseDto<>(value).toResponseEntity(HttpStatus.OK);
    }

    public static <T> @NotNull ResponseEntity<Response<T>> emptySuccess() {
        return success(null);
    }

    public static <T> ResponseEntity<Response<T>> failure(@NotNull HttpStatusCode statusCode, @Nullable String failureContext) {
        return new ResponseDto<T>(failureContext).toResponseEntity(statusCode);
    }
}
