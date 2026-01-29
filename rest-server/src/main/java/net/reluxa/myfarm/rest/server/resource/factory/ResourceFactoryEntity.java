package net.reluxa.myfarm.rest.server.resource.factory;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.factory.ResourceFactory;
import net.reluxa.myfarm.resource.factory.production.ResourceProduction;
import net.reluxa.myfarm.rest.server.actor.ActorEntity;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_factory")
@Getter
@Setter
@NoArgsConstructor
public class ResourceFactoryEntity extends ActorEntity implements ResourceFactory, Serializable {
    @OneToOne
    private LevelHolderEntity levelHolder;

    @Version
    @Column(nullable = false)
    private Integer version;

    @OneToMany(mappedBy = "factory", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE, CascadeType.REFRESH, CascadeType.DETACH}, orphanRemoval = true)
    private Collection<ResourceProductionEntity> productions;

    @Override
    public @NotNull Collection<ResourceProduction> getProductions() {
        if (productions == null) {
            return new ArrayList<>();
        }
        return productions.stream()
            .filter(prod -> !prod.isCollected())
            .map(ResourceProduction.class::cast)
            .toList();
    }

    public @Nullable Collection<ResourceProductionEntity> getAllProductions() {
        return productions;
    }

    public void addProduction(@NotNull ResourceProductionEntity productionEntity) {
        if (this.productions != null) {
            this.productions.add(productionEntity);
        } else {
            this.productions = new ArrayList<>();
            this.productions.add(productionEntity);
        }
    }

    public void removeProduction(UUID productionId) {
        this.productions.removeIf(entity -> Objects.equals(productionId, entity.getId()));
    }
}
