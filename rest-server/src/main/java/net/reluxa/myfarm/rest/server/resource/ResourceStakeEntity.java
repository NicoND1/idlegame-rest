package net.reluxa.myfarm.rest.server.resource;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceStake;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_stake")
@Getter
@Setter
@NoArgsConstructor
public class ResourceStakeEntity implements ResourceStake, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @OneToMany(mappedBy = "stake", cascade = CascadeType.ALL)
    private Collection<ResourceStakeItemEntity> items;

    @Override
    public @NotNull Collection<ResourceAmount> getInput() {
        return getItems(ResourceStakeItemEntity.Destination.INPUT);
    }

    @Override
    public @NotNull Collection<ResourceAmount> getOutput() {
        return getItems(ResourceStakeItemEntity.Destination.OUTPUT);
    }

    private Collection<ResourceAmount> getItems(ResourceStakeItemEntity.Destination destination) {
        return this.items.stream()
            .filter(item -> item.getDestination() == destination)
            .collect(Collectors.toList());
    }
}
