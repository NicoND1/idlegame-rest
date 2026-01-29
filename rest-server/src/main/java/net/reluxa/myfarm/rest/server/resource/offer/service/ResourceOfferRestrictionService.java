package net.reluxa.myfarm.rest.server.resource.offer.service;

import net.reluxa.myfarm.resource.offer.ResourceOfferRestrictionDto;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferConsumeRequest;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import net.reluxa.myfarm.rest.server.resource.offer.ResourceOfferRestrictionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ResourceOfferRestrictionService {
    @NotNull List<ResourceOfferRestrictionEntity> listAll(UUID profileId);

    @NotNull ResourceTransferResponse<ResourceOfferRestrictionDto> consume(
        @NotNull ResourceOfferConsumeRequest request
    );
}
