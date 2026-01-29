package net.reluxa.myfarm.rest.response;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import net.reluxa.myfarm.rest.quest.QuestProgressResponseDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

/**
 * @author Nico_ND1
 */
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes(value = {
    @JsonSubTypes.Type(value = ResponseDto.class, name = "default"),
    @JsonSubTypes.Type(value = ProfileResponseDto.class, name = "pr"),
    @JsonSubTypes.Type(value = ResourceTransferResponseDto.class, name = "ptr"),
    @JsonSubTypes.Type(value = ProfileAndResourceTransferResponseDto.class, name = "prtr"),
    @JsonSubTypes.Type(value = QuestProgressResponseDto.class, name = "qpr")
})
public interface Response<T> {
    @NotNull T getValue();

    @Nullable String getFailureContext();

    default boolean isSuccess() {
        return getFailureContext() == null;
    }

    default @NotNull ResponseEntity<Response<T>> toResponseEntity(@NotNull HttpStatusCode statusCode) {
        return ResponseEntity.status(statusCode).body(this);
    }

    default @NotNull ResponseEntity<Response<T>> toOkResponse() {
        return toResponseEntity(HttpStatus.OK);
    }
}
