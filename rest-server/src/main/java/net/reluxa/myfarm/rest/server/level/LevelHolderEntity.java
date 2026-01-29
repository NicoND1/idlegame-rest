package net.reluxa.myfarm.rest.server.level;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.level.LevelHolder;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */

@Entity
@Table(name = "level_holder")
@Data
@NoArgsConstructor
public class LevelHolderEntity implements LevelHolder, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private int level;

    @Column(nullable = false)
    private double experience;

    @OneToOne(orphanRemoval = true, cascade = CascadeType.ALL)
    private LevelIncreaseEntity increase;
}
