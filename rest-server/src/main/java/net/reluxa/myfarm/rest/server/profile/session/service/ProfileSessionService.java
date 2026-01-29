package net.reluxa.myfarm.rest.server.profile.session.service;

import net.reluxa.myfarm.profile.session.ProfileSessionOwner;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.session.ProfileSessionEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileSessionService {
    @NotNull ProfileSessionEntity create(@NotNull UUID profileId, @NotNull UUID member);

    @NotNull ProfileSessionEntity addMember(@NotNull UUID sessionId, @NotNull UUID member);

    @NotNull ProfileEntity claim(@NotNull UUID sessionId, @NotNull ProfileSessionOwner owner);

    @NotNull ProfileEntity finishLoad(@NotNull UUID sessionId);

    @NotNull ProfileEntity delete(@NotNull UUID sessionId, @Nullable Integer endTick);
}
