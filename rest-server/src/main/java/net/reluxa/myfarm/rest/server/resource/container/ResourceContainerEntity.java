package net.reluxa.myfarm.rest.server.resource.container;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.container.ResourceContainer;
import net.reluxa.myfarm.resource.container.ResourceContainerEntry;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_container")
@Getter
@Setter
@NoArgsConstructor
public class ResourceContainerEntity implements ResourceContainer, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @OneToMany(mappedBy = "container", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<ResourceContainerEntryEntity> entries;

    @Override
    public @NotNull Collection<ResourceContainerEntry> getEntries() {
        return entries.stream().map(ResourceContainerEntry.class::cast).toList();
    }

    public @NotNull Collection<ResourceContainerEntryEntity> getEntryEntities() {
        return entries;
    }
}
