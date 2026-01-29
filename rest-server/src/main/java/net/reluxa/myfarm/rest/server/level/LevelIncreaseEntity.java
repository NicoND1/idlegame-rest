package net.reluxa.myfarm.rest.server.level;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.level.LevelIncrease;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "level_holder_increase")
@Data
@NoArgsConstructor
public class LevelIncreaseEntity implements LevelIncrease, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private long duration;

    @Column(nullable = false)
    private long initialDuration;

    @Column(nullable = false)
    private boolean running;

    @Column(nullable = false)
    private boolean finished;
}
