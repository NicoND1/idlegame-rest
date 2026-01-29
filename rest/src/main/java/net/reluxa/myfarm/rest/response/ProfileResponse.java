package net.reluxa.myfarm.rest.response;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileResponse<T> extends Response<T> {
    @NotNull UUID getProfileId();

    @Nullable UUID getInvolvedPlayer();
}
