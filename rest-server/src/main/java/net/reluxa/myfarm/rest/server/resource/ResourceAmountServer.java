package net.reluxa.myfarm.rest.server.resource;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.Resource;
import net.reluxa.myfarm.resource.ResourceAmount;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResourceAmountServer implements ResourceAmount {
    private Resource resource;
    private int amount;

    public static @NotNull ResourceAmountServer of(@NotNull ResourceAmount resourceAmount) {
        return new ResourceAmountServer(
            resourceAmount.getResource(),
            resourceAmount.getAmount()
        );
    }
}
