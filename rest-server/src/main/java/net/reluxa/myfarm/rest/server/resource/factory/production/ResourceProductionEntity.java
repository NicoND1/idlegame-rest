package net.reluxa.myfarm.rest.server.resource.factory.production;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.factory.production.ResourceProduction;
import net.reluxa.myfarm.rest.server.position.PositionEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryEntity;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_production")
@Getter
@Setter
@NoArgsConstructor
public class ResourceProductionEntity implements ResourceProduction, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column
    private String name;

    @Column
    private String producerName;

    @Column
    private Double expReward;

    @ManyToOne
    @JoinColumn(name = "factory_id", nullable = false)
    private ResourceFactoryEntity factory;

    @Column(nullable = false)
    private long duration;

    @Column(nullable = false)
    private long initialDuration;

    @Column(nullable = false)
    private boolean collected;

    @Column(nullable = false)
    private boolean running;

    @Column(nullable = false)
    private boolean finished;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT false")
    private boolean spoiled;

    @OneToOne
    private ResourceStakeEntity stake;

    @OneToOne
    private PositionEntity position;
}
