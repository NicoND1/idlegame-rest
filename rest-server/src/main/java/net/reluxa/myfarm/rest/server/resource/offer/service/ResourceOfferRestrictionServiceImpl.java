package net.reluxa.myfarm.rest.server.resource.offer.service;

import jakarta.transaction.Transactional;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.offer.ResourceOfferRestrictionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferConsumeRequest;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import net.reluxa.myfarm.rest.response.ResourceTransferResponseDto;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import net.reluxa.myfarm.rest.server.resource.offer.ResourceOfferRestrictionEntity;
import net.reluxa.myfarm.rest.server.resource.offer.ResourceOfferRestrictionRepository;
import net.reluxa.myfarm.rest.server.resource.service.ResourceService;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
public class ResourceOfferRestrictionServiceImpl implements ResourceOfferRestrictionService {
    private final ResourceOfferRestrictionRepository repository;
    private final ResourceContainerEntryService containerEntryService;
    private final ResourceService resourceService;
    private final ProfileService profileService;

    public ResourceOfferRestrictionServiceImpl(ResourceOfferRestrictionRepository repository, ResourceContainerEntryService containerEntryService, ResourceService resourceService, ProfileService profileService) {
        this.repository = repository;
        this.containerEntryService = containerEntryService;
        this.resourceService = resourceService;
        this.profileService = profileService;
    }

    @Override
    public @NotNull List<ResourceOfferRestrictionEntity> listAll(UUID profileId) {
        return this.repository.findAllByProfile_Id(profileId).stream().toList();
    }

    @Override
    @Transactional
    public @NotNull ResourceTransferResponse<ResourceOfferRestrictionDto> consume(@NotNull ResourceOfferConsumeRequest request) {
        ResourceAmount output = findRelevantResource(request.getStake());
        ResourceEntity outputResource = this.resourceService.find(output.getResource());

        ProfileEntity profile = this.profileService.findById(request.getProfileId()).orElseThrow(EntityNotFoundException::new);

        Timestamp currentTimestamp = Timestamp.from(new Date().toInstant());

        Optional<ResourceOfferRestrictionEntity> optionalRestriction = this.repository.findByProfile_IdAndResource(request.getProfileId(), outputResource);
        ResourceOfferRestrictionEntity restrictionEntity;
        if (optionalRestriction.isEmpty()) {
            restrictionEntity = new ResourceOfferRestrictionEntity();
            restrictionEntity.setResource(outputResource);
            restrictionEntity.setProfile(profile);
            restrictionEntity.setConsumedAmount(output.getAmount());
            restrictionEntity.setExpiry(Timestamp.from(currentTimestamp.toInstant().plusMillis(request.getExpiry())));
        } else {
            restrictionEntity = optionalRestriction.get();
        }

        if (restrictionEntity.getConsumedAmount() >= request.getMaxUses()) {
            throw new ResponseStatusException(HttpStatus.LOCKED, "Max uses reached");
        }

        ResourceContainerTransfer transfer = this.containerEntryService.transfer(request.getContainerId(), ResourceStakeServer.of(request.getStake()), request.isFailInsufficientInput());
        if (transfer.isEmpty()) {
            restrictionEntity.setConsumedAmount(restrictionEntity.getConsumedAmount() - output.getAmount());
        }

        this.repository.save(restrictionEntity);
        return ResourceTransferResponseDto.of(ResourceOfferRestrictionDto.of(restrictionEntity), List.of(transfer));
    }

    private @NotNull ResourceAmount findRelevantResource(@NotNull ResourceStake stake) {
        Optional<ResourceAmount> dominantInput = stake.getDominantInput();
        if (dominantInput.isPresent()) {
            ResourceAmount resourceAmount = dominantInput.get();
            if (!"money".equals(resourceAmount.getResource().getName())) {
                return resourceAmount;
            }
        }

        Optional<ResourceAmount> dominantOutput = stake.getDominantOutput();
        if (dominantOutput.isPresent()) {
            ResourceAmount resourceAmount = dominantOutput.get();
            if (!"money".equals(resourceAmount.getResource().getName())) {
                return resourceAmount;
            }
        }

        throw new IllegalArgumentException("Stake must have at least one non-money input or output");
    }
}
