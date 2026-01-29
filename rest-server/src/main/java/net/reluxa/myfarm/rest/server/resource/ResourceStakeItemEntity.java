package net.reluxa.myfarm.rest.server.resource;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.ResourceAmount;

import java.io.Serializable;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_stake_item")
@Getter
@Setter
@NoArgsConstructor
public class ResourceStakeItemEntity implements ResourceAmount, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private Destination destination;

    @ManyToOne
    private ResourceEntity resource;

    @Column(nullable = false)
    private int amount;

    @ManyToOne
    @JoinColumn(name = "stake_id", nullable = false)
    private ResourceStakeEntity stake;

    public enum Destination {
        INPUT,
        OUTPUT
    }
}
