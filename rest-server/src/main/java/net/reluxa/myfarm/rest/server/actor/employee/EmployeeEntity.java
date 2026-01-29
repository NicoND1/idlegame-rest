package net.reluxa.myfarm.rest.server.actor.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.actor.employee.Employee;
import net.reluxa.myfarm.actor.employee.EmployeeAttributes;
import net.reluxa.myfarm.actor.employee.EmployeeType;
import net.reluxa.myfarm.rest.server.actor.ActorEntity;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;

/**
 * @author Nico_ND1
 */
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "employee")
@Data
@NoArgsConstructor
public class EmployeeEntity extends ActorEntity implements Employee, Serializable {
    @Column(nullable = false)
    private EmployeeType type;

    @OneToOne
    private LevelHolderEntity levelHolder;

    @OneToOne
    private ResourceContainerEntity storage;

    @Column
    private String customName;

    @Override
    public @NotNull EmployeeAttributes getAttributes() {
        return new EmployeeAttributes(this.customName);
    }
}
