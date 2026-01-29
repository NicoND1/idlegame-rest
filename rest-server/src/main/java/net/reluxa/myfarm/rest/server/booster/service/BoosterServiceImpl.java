package net.reluxa.myfarm.rest.server.booster.service;

import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.booster.BoosterDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.booster.CreateBoosterRequest;
import net.reluxa.myfarm.rest.booster.ProlongBoosterRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import net.reluxa.myfarm.rest.server.booster.BoosterEntity;
import net.reluxa.myfarm.rest.server.booster.BoosterRepository;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class BoosterServiceImpl implements BoosterService {
    private final ResourceContainerEntryService resourceContainerEntryService;
    private final BoosterRepository repository;
    private final ProfileService profileService;

    public BoosterServiceImpl(ResourceContainerEntryService resourceContainerEntryService, BoosterRepository repository, ProfileService profileService) {
        this.resourceContainerEntryService = resourceContainerEntryService;
        this.repository = repository;
        this.profileService = profileService;
    }

    @Override
    public @NotNull List<BoosterDto> findByProfile(@NotNull UUID profileId) {
        return this.repository.findByProfileId(profileId).stream()
            .map(BoosterDto::of)
            .toList();
    }

    @Override
    @Transactional
    public @NotNull ProfileAndResourceTransferResponse<BoosterDto> create(@NotNull UUID profileId, @NotNull CreateBoosterRequest request) {
        List<ResourceContainerTransferDto> transfers = new ArrayList<>(1);
        if (request.getRequiredStakeContainerId() != null && request.getRequiredStake() != null) {
            ResourceContainerTransfer transfer = this.resourceContainerEntryService.transfer(request.getRequiredStakeContainerId(), ResourceStakeServer.of(request.getRequiredStake()), true);
            transfers.add(ResourceContainerTransferDto.of(transfer));
        }

        log.debug("Creating booster for profile with ID {}", profileId);

        BoosterEntity booster = new BoosterEntity();
        booster.setProfileId(profileId);
        booster.setName(request.getName());
        booster.setTargetName(request.getTargetName());
        booster.setValue(request.getValue());
        booster.setInitialDuration(request.getDuration());
        booster.setRunning(request.isRunning());

        BoosterEntity boosterEntity = this.repository.save(booster);
        log.debug("Booster created with ID {}", boosterEntity.getId());
        return new ProfileAndResourceTransferResponseDto<>(BoosterDto.of(booster), null, booster.getProfileId(), null, transfers);
    }

    @Override
    @Transactional
    public void finish(@NotNull UUID boosterId) {
        log.info("Finishing booster with ID {}", boosterId);
        BoosterEntity booster = this.repository.findById(boosterId).orElseThrow(EntityNotFoundException::new);
        log.info("Booster with ID {} finished and will be deleted", boosterId);
        this.repository.delete(booster);
    }

    @Override
    @Transactional
    public @NotNull ProfileAndResourceTransferResponse<BoosterDto> prolong(@NotNull UUID boosterId, @NotNull ProlongBoosterRequest request) {
        List<ResourceContainerTransferDto> transfers = new ArrayList<>(1);
        if (request.getRequiredStake() != null && request.getRequiredStakeContainerId() != null) {
            ResourceContainerTransfer transfer = this.resourceContainerEntryService.transfer(request.getRequiredStakeContainerId(), ResourceStakeServer.of(request.getRequiredStake()), true);
            transfers.add(ResourceContainerTransferDto.of(transfer));
        }

        log.debug("Prolonging booster with ID {} by {}", boosterId, request.getDurationAddition());

        BoosterEntity booster = this.repository.findById(boosterId).orElseThrow(EntityNotFoundException::new);
        booster.setInitialDuration(booster.getDuration() + request.getDurationAddition());
        this.repository.save(booster);

        return new ProfileAndResourceTransferResponseDto<>(BoosterDto.of(booster), null, booster.getProfileId(), null, transfers);
    }

    @Override
    public @NotNull BoosterDto setDuration(@NotNull UUID boosterId, long duration) {
        BoosterEntity booster = this.repository.findById(boosterId).orElseThrow(EntityNotFoundException::new);
        booster.setDuration(duration);
        this.repository.save(booster);
        return BoosterDto.of(booster);
    }
}
