package net.reluxa.myfarm.rest.server.resource.container;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.container.ResourceContainerEntry;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_container_entry")
@NoArgsConstructor
@Getter
@Setter
public class ResourceContainerEntryEntity implements ResourceContainerEntry, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @ManyToOne
    private ResourceEntity resource;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinTable(
        name = "resource_container_entries",
        joinColumns = @JoinColumn(name = "entries_id"),
        inverseJoinColumns = @JoinColumn(name = "resource_container_entity_id")
    )
    private ResourceContainerEntity container;

    @Column(nullable = false)
    private int amount;
}
