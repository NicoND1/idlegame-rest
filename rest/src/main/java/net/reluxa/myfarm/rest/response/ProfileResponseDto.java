package net.reluxa.myfarm.rest.response;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@NoArgsConstructor
@SuperBuilder
@Getter
@ToString(callSuper = true)
@JsonTypeName("pr")
public class ProfileResponseDto<T> implements ProfileResponse<T> {
    private T value;
    private String failureContext;

    private UUID profileId;
    private UUID involvedPlayer;

    @Override
    public @NotNull UUID getProfileId() {
        return this.profileId;
    }
}
