package net.reluxa.myfarm.rest.quest;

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
@JsonTypeName("qpr")
public class QuestProgressResponseDto<T> implements QuestProgressResponse<T> {
    private T value;
    private String failureContext;

    private boolean completed;
    private List<ResourceContainerTransferDto> transferDtos;

    public static <T> @NotNull QuestProgressResponseDto<T> of(
        @Nullable T value,
        boolean completed,
        @NotNull List<ResourceContainerTransfer> transfers
    ) {
        return new QuestProgressResponseDto<>(
            value, null,
            completed,
            transfers.stream().map(ResourceContainerTransferDto.class::cast).toList()
        );
    }

    @Override
    public @NotNull List<ResourceContainerTransfer> getTransfers() {
        return this.transferDtos.stream().map(ResourceContainerTransfer.class::cast).toList();
    }
}
