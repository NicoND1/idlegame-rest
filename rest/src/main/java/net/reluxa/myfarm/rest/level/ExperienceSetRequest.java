package net.reluxa.myfarm.rest.level;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
public class ExperienceSetRequest {
    private double experience;
    private Integer level;
    private Integer levelIncreases;

    public static @NotNull ExperienceSetRequest of(double experience) {
        return new ExperienceSetRequest(experience, null, null);
    }

    public static @NotNull ExperienceSetRequest withLevel(double experience, int level) {
        return new ExperienceSetRequest(experience, level, null);
    }

    public static @NotNull ExperienceSetRequest withLevelIncreases(double experience, int levelIncreases) {
        return new ExperienceSetRequest(experience, null, levelIncreases);
    }
}
