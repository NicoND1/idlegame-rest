package net.reluxa.myfarm.rest.server.server;

import net.reluxa.myfarm.profile.session.ProfileSessionOwner;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface Server extends ProfileSessionOwner {
    @NotNull UUID getId();

    @NotNull String getName();

    int getSize();

    @Override
    default @NotNull UUID getServiceId() {
        return getId();
    }

    @Override
    default @NotNull String getServiceName() {
        return getName();
    }
}
