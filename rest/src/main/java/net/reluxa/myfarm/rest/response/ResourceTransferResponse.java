package net.reluxa.myfarm.rest.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * @author Nico_ND1
 */
public interface ResourceTransferResponse<T> extends Response<T> {
    @JsonIgnore
    @NotNull List<ResourceContainerTransfer> getTransfers();
}
