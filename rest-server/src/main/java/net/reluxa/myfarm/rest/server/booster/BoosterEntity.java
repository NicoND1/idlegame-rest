package net.reluxa.myfarm.rest.server.booster;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.booster.Booster;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.data.annotation.CreatedDate;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "booster")
@Data
@NoArgsConstructor
public class BoosterEntity implements Booster, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @CreatedDate
    private Date timeCreated;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @JoinColumn(table = "profile", referencedColumnName = "id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private UUID profileId;

    @Column(nullable = false)
    private String targetName;

    @Column(name = "booster_value", nullable = false)
    private double value;

    @Column(nullable = false)
    private long duration;

    @Column(nullable = false)
    private long initialDuration;

    @Column(nullable = false)
    private boolean running;

    @Column(nullable = false)
    private boolean finished;
}
