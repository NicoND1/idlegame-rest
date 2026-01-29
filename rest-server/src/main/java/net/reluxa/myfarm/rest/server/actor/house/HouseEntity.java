package net.reluxa.myfarm.rest.server.actor.house;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.actor.house.House;
import net.reluxa.myfarm.rest.server.actor.ActorEntity;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;

import java.io.Serializable;

/**
 * @author Nico_ND1
 */
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "house")
@Data
@NoArgsConstructor
public class HouseEntity extends ActorEntity implements House, Serializable {
    @OneToOne
    private LevelHolderEntity levelHolder;
}
