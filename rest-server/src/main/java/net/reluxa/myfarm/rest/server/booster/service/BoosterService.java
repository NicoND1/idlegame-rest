package net.reluxa.myfarm.rest.server.booster.service;

import net.reluxa.myfarm.booster.BoosterDto;
import net.reluxa.myfarm.rest.booster.CreateBoosterRequest;
import net.reluxa.myfarm.rest.booster.ProlongBoosterRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface BoosterService {
    @NotNull List<BoosterDto> findByProfile(@NotNull UUID profileId);

    @NotNull ProfileAndResourceTransferResponse<BoosterDto> create(@NotNull UUID profileId, @NotNull CreateBoosterRequest request);

    void finish(@NotNull UUID boosterId);

    @NotNull ProfileAndResourceTransferResponse<BoosterDto> prolong(@NotNull UUID boosterId, @NotNull ProlongBoosterRequest request);

    @NotNull BoosterDto setDuration(@NotNull UUID boosterId, long duration);
}
