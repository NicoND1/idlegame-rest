package net.reluxa.myfarm.rest.response;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@ToString(callSuper = true)
@JsonTypeName("ptr")
public class ResourceTransferResponseDto<T> implements ResourceTransferResponse<T> {
    private T value;
    private String failureContext;

    private List<ResourceContainerTransferDto> transferDtos;

    public static <T> @NotNull ResourceTransferResponseDto<T> of(
        @Nullable T value,
        @NotNull List<ResourceContainerTransfer> transfers
    ) {
        return new ResourceTransferResponseDto<>(
            value, null,
            transfers.stream().map(ResourceContainerTransferDto.class::cast).toList()
        );
    }

    @Override
    public @NotNull List<ResourceContainerTransfer> getTransfers() {
        return this.transferDtos.stream().map(ResourceContainerTransfer.class::cast).toList();
    }
}
