package net.reluxa.myfarm.rest.server.test.profile;

import lombok.Getter;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.LevelHolderRepository;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.ProfileRepository;
import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberEntity;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Component
@Getter
public abstract class ProfileEntityProvider {
    private final ProfileEntity profile;
    private final UUID ownerUniqueId;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private LevelHolderRepository levelHolderRepository;

    public ProfileEntityProvider() {
        this.ownerUniqueId = UUID.randomUUID();

        this.profile = new ProfileEntity();

        LevelHolderEntity levelHolder = new LevelHolderEntity();
        levelHolder.setTimeCreated(new Date());

        this.profile.setLevelHolder(levelHolder);

        ProfileMemberEntity member = new ProfileMemberEntity();
        member.setProfile(this.profile);
        member.setUniqueId(this.ownerUniqueId);
        this.profile.setMembers(List.of());
    }

    @BeforeEach
    public void setup() {
        this.levelHolderRepository.save(this.profile.getLevelHolder());
        this.profileRepository.save(this.profile);
    }
}
