package net.reluxa.myfarm.rest.response;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/**
 * @author Nico_ND1
 */
@NoArgsConstructor
@SuperBuilder
@Getter
@ToString(callSuper = true)
@JsonTypeName("default")
public class ResponseDto<T> implements Response<T> {
    private T value;
    private String failureContext;

    public ResponseDto(T value) {
        this.value = value;
    }

    public ResponseDto(String failureContext) {
        this.failureContext = failureContext;
    }
}
