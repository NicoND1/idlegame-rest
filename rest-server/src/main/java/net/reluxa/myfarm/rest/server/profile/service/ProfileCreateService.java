package net.reluxa.myfarm.rest.server.profile.service;

import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileCreateService {
    @NotNull ProfileEntity create(@NotNull UUID owner);
}
