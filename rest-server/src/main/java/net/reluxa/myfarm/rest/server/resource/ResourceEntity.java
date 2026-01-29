package net.reluxa.myfarm.rest.server.resource;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.Resource;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource")
@Getter
@Setter
@NoArgsConstructor
public class ResourceEntity implements Resource, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Version
    @Column(nullable = false)
    private Integer version;

    @OneToOne(orphanRemoval = true, cascade = CascadeType.ALL)
    private ResourceMetadataEntity metadata;

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Resource that)) return false;

        if (getMetadata() != null) {
            if (that.getMetadata() == null) {
                return false;
            }
            return getName().equals(that.getName()) && getMetadata().equals(that.getMetadata());
        }
        return getName().equals(that.getName());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getId());
        result = 31 * result + Objects.hashCode(getName());
        result = 31 * result + Objects.hashCode(getMetadata());
        return result;
    }
}
