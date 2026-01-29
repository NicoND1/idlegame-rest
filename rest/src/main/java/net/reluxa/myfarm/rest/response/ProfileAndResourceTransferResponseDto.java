package net.reluxa.myfarm.rest.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@ToString(callSuper = true)
@JsonTypeName("prtr")
public class ProfileAndResourceTransferResponseDto<T> implements ProfileAndResourceTransferResponse<T> {
    private T value;
    private String failureContext;

    private UUID profileId;
    private UUID involvedPlayer;

    private List<ResourceContainerTransferDto> transferDtos;

    public static <T> @NotNull ProfileAndResourceTransferResponseDto<T> of(
        @Nullable T value,
        @NotNull UUID profileId,
        @Nullable UUID involvedPlayer,
        @NotNull List<ResourceContainerTransfer> transfers
    ) {
        return new ProfileAndResourceTransferResponseDto<>(
            value, null,
            profileId,
            involvedPlayer,
            transfers.stream().map(ResourceContainerTransferDto.class::cast).toList()
        );
    }

    @Override
    public @NotNull UUID getProfileId() {
        return this.profileId;
    }

    @Override
    public @Nullable UUID getInvolvedPlayer() {
        return this.involvedPlayer;
    }

    @Override
    @JsonIgnore
    public @NotNull List<ResourceContainerTransfer> getTransfers() {
        return this.transferDtos.stream().map(ResourceContainerTransfer.class::cast).toList();
    }
}
