package net.reluxa.myfarm.rest.server.resource;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.resource.Resource;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceStake;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ResourceStakeServer implements ResourceStake, Cloneable {
    private List<ResourceAmountServer> serverInput;
    private List<ResourceAmountServer> serverOutput;

    public static @NotNull ResourceStakeServer create() {
        return new ResourceStakeServer(new ArrayList<>(), new ArrayList<>());
    }

    public static @NotNull ResourceStakeServer of(@NotNull ResourceStake stake) {
        return new ResourceStakeServer(
            stake.getInput().stream().map(ResourceAmountServer::of).toList(),
            stake.getOutput().stream().map(ResourceAmountServer::of).toList()
        );
    }

    public @NotNull ResourceStakeServer addInput(@NotNull Resource resource, int amount) {
        this.serverInput.add(new ResourceAmountServer(resource, amount));
        return this;
    }

    public @NotNull ResourceStakeServer addOutput(@NotNull Resource resource, int amount) {
        this.serverOutput.add(new ResourceAmountServer(resource, amount));
        return this;
    }

    @Override
    public @NotNull Collection<ResourceAmount> getInput() {
        return this.serverInput.stream().map(ResourceAmount.class::cast).toList();
    }

    public boolean isInputEmpty() {
        return this.serverInput.isEmpty() || this.serverInput.stream().allMatch(ra -> ra.getAmount() <= 0);
    }

    public boolean isOutputEmpty() {
        return this.serverOutput.isEmpty() || this.serverOutput.stream().allMatch(ra -> ra.getAmount() <= 0);
    }

    public boolean isEmpty() {
        return isInputEmpty() && isOutputEmpty();
    }

    @Override
    public @NotNull Collection<ResourceAmount> getOutput() {
        return this.serverOutput.stream().map(ResourceAmount.class::cast).toList();
    }

    @Override
    public @NotNull ResourceStakeServer clone() {
        return ResourceStakeServer.of(this);
    }
}
