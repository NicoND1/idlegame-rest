package net.reluxa.myfarm.rest.server.quest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.ProfileRepository;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileRepository;
import net.reluxa.myfarm.rest.server.quest.QuestRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class QuestFindServiceImpl implements QuestFindService {
    private final QuestRepository questRepository;
    private final QuestProfileRepository questProfileRepository;
    private final ProfileService profileService;
    private final ProfileRepository profileRepository;

    @Autowired
    public QuestFindServiceImpl(QuestRepository questRepository, QuestProfileRepository questProfileRepository, ProfileService profileService, ProfileRepository profileRepository) {
        this.questRepository = questRepository;
        this.questProfileRepository = questProfileRepository;
        this.profileService = profileService;
        this.profileRepository = profileRepository;
    }

    @Override
    public @NotNull Optional<QuestEntity> find(@NotNull UUID id) {
        return this.questRepository.findById(id);
    }

    @Override
    public @NotNull QuestProfileEntity findByProfile(@NotNull UUID profileId) {
        ProfileEntity profile = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);
        return this.questProfileRepository.findByProfile_Id(profileId).orElseGet(() -> {
            QuestProfileEntity questProfile = new QuestProfileEntity();
            questProfile.setName("name"); // TODO (we dont need a name, but its not nullable)
            questProfile.setQuests(new ArrayList<>());
            questProfile.setProfile(profile);

            this.questProfileRepository.save(questProfile);
            log.debug("Created new quest profile for profile with id: {}", profileId);
            return questProfile;
        });
    }
}
