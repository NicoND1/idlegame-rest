package net.reluxa.myfarm.rest.server.resource;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.ResourceMetadata;

import java.io.Serializable;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_metadata")
@Getter
@Setter
@NoArgsConstructor
public class ResourceMetadataEntity implements ResourceMetadata, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    @Version
    private Integer version;

    @Column
    private Double weight;

    @Column
    private Double quality;

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ResourceMetadata that)) return false;

        return (this.weight == null ? that.getWeight() == null : this.weight.equals(that.getWeight())) &&
            (this.quality == null ? that.getQuality() == null : this.quality.equals(that.getQuality()));
    }
}
