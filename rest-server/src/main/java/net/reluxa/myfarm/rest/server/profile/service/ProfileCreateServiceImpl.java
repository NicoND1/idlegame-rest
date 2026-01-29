package net.reluxa.myfarm.rest.server.profile.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.profile.member.ProfileMember;
import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.ProfileRepository;
import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberEntity;
import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberRepository;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ProfileCreateServiceImpl implements ProfileCreateService {
    private final ProfileRepository profileRepository;
    private final ProfileMemberRepository memberRepository;
    private final LevelHolderService levelHolderService;
    private final ResourceContainerService containerService;
    private final DefaultProfileConfig defaultProfileConfig;

    @Autowired
    public ProfileCreateServiceImpl(ProfileRepository profileRepository, ProfileMemberRepository memberRepository, LevelHolderService levelHolderService, ResourceContainerService containerService, DefaultProfileConfig defaultProfileConfig) {
        this.profileRepository = profileRepository;
        this.memberRepository = memberRepository;
        this.levelHolderService = levelHolderService;
        this.containerService = containerService;
        this.defaultProfileConfig = defaultProfileConfig;
    }

    @Override
    @Transactional
    public @NotNull ProfileEntity create(@NotNull UUID owner) {
        log.debug("Creating profile for owner {}", owner);

        ProfileEntity profile = new ProfileEntity();
        profile.setTimeCreated(new Date());
        profile.setName(this.defaultProfileConfig.getName());
        if (this.defaultProfileConfig.getDefaultContainerStake() != null) {
            profile.setStorage(this.containerService.create(this.defaultProfileConfig.getDefaultContainerStake()));
        } else {
            profile.setStorage(this.containerService.create());
        }
        profile.setLevelHolder(this.levelHolderService.create());

        ProfileMemberEntity member = new ProfileMemberEntity();
        member.setTimeCreated(new Date());
        member.setProfile(profile);
        member.setUniqueId(owner);
        member.setRole(ProfileMember.Role.ADMIN);

        profile.setMembers(List.of(member));

        log.debug("Saving profile {}", profile);

        this.profileRepository.save(profile);
        this.memberRepository.save(member);

        log.debug("Profile successfully created for owner {}", owner);
        return profile;
    }
}
