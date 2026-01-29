package net.reluxa.myfarm.rest.server.resource.factory.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceAmountDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.factory.ResourceFactoryDto;
import net.reluxa.myfarm.resource.factory.production.ResourceProductionDto;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponse;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryEntity;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryRepository;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceFactoryServiceImpl implements ResourceFactoryService {
    private final ResourceFactoryRepository resourceFactoryRepository;
    private final ProfileService profileService;
    private final LevelHolderService levelHolderService;
    private final ResourceProductionRepository productionRepository;
    private final ResourceContainerEntryService resourceContainerEntryService;

    @Autowired
    public ResourceFactoryServiceImpl(
        ResourceFactoryRepository resourceFactoryRepository,
        ProfileService profileService,
        LevelHolderService levelHolderService,
        ResourceProductionRepository productionRepository,
        ResourceContainerEntryService resourceContainerEntryService
    ) {
        this.resourceFactoryRepository = resourceFactoryRepository;
        this.profileService = profileService;
        this.levelHolderService = levelHolderService;
        this.productionRepository = productionRepository;
        this.resourceContainerEntryService = resourceContainerEntryService;
    }

    @Override
    @CacheEvict(value = "resourceFactory", key = "#result.id")
    @Transactional
    public @NotNull ResourceFactoryEntity create(@NotNull UUID profileId, @NotNull String name, @Nullable Integer level) {
        log.debug("Creating new resource factory for profile {}", profileId);

        ProfileEntity profile = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);
        LevelHolderEntity levelHolder = this.levelHolderService.create(level);

        ResourceFactoryEntity entity = new ResourceFactoryEntity();
        entity.setTimeCreated(new Date());
        entity.setName(name);
        entity.setProfile(profile);
        entity.setLevelHolder(levelHolder);

        this.resourceFactoryRepository.save(entity);
        log.debug("Created new resource factory with id {}", entity.getId());
        return entity;
    }

    @Override
    public @NotNull Collection<ResourceFactoryEntity> findByProfile(@NotNull UUID profileId) {
        return this.resourceFactoryRepository.findByProfile_Id(profileId);
    }

    @Override
    @CachePut(value = "resourceFactory", key = "#id")
    public @NotNull Optional<ResourceFactoryEntity> find(@NotNull UUID id) {
        return this.resourceFactoryRepository.findById(id);
    }

    @Override
    @CacheEvict(value = "resourceFactory", key = "#factoryId")
    public @NotNull ProfileAndResourceTransferResponse<ResourceFactoryDto> deleteFactory(@NotNull UUID factoryId) {
        ResourceFactoryEntity factoryEntity = this.resourceFactoryRepository.findById(factoryId).orElseThrow(EntityNotFoundException::new);
        ProfileEntity profile = factoryEntity.getProfile();

        List<ResourceContainerTransfer> transfers = new ArrayList<>();
        Collection<ResourceProductionEntity> productions = factoryEntity.getAllProductions();
        if (productions != null && !productions.isEmpty()) {
            List<ResourceAmount> stakeOutput = new ArrayList<>();
            List<UUID> productionsToDelete = new ArrayList<>();

            for (ResourceProductionEntity production : productions) {
                ResourceStakeEntity stake = production.getStake();

                if (!stake.getInput().isEmpty()) {
                    stakeOutput.addAll(stake.getInput());
                }

                productionsToDelete.add(production.getId());
            }

            if (!stakeOutput.isEmpty()) {
                ResourceContainerEntity storage = profile.getStorage();

                ResourceStakeServer transferStake = ResourceStakeServer.of(ResourceStakeDto.builder().output(stakeOutput.stream()
                        .map(ResourceAmountDto::of).toList())
                    .build());
                assert storage.getId() != null;
                ResourceContainerTransfer transfer = this.resourceContainerEntryService.transfer(storage.getId(), transferStake, false);
                transfers.add(transfer);
            }

            this.productionRepository.deleteAllById(productionsToDelete);
        }

        this.resourceFactoryRepository.delete(factoryEntity);
        return ProfileAndResourceTransferResponseDto.of(ResourceFactoryDto.of(factoryEntity), profile.getId(), null, transfers);
    }

    @Override
    @CacheEvict(value = "resourceProduction", key = "#productionId")
    @Transactional
    public @NotNull ProfileAndResourceTransferResponse<ResourceProductionDto> deleteProduction(@NotNull UUID factoryId, @NotNull UUID productionId) {
        log.debug("Deleting production {} from factory {}", productionId, factoryId);
        ResourceFactoryEntity factoryEntity = this.resourceFactoryRepository.findById(factoryId).orElseThrow(EntityNotFoundException::new);
        ProfileEntity profile = factoryEntity.getProfile();

        ResourceProductionEntity productionEntity = this.productionRepository.findById(productionId).orElseThrow(EntityNotFoundException::new);
        ResourceStakeEntity stake = productionEntity.getStake();
        List<ResourceContainerTransfer> transfers = new ArrayList<>();
        if (!stake.getInput().isEmpty()) {
            ResourceContainerEntity storage = profile.getStorage();

            ResourceStakeServer transferStake = ResourceStakeServer.of(ResourceStakeDto.builder().output(stake.getInput()
                .stream().map(ResourceAmountDto::of).toList()).build());
            assert storage.getId() != null;
            ResourceContainerTransfer transfer = this.resourceContainerEntryService.transfer(storage.getId(), transferStake, false);
            transfers.add(transfer);
        }

        this.productionRepository.deleteById(productionId);

        //factoryEntity.removeProduction(productionId);
        //this.resourceFactoryRepository.save(factoryEntity);
        return ProfileAndResourceTransferResponseDto.of(ResourceProductionDto.of(productionEntity), profile.getId(), null, transfers);
    }
}
