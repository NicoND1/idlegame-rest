package net.reluxa.myfarm.rest.server.position;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import net.reluxa.myfarm.position.Position;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Getter
@Setter
public class PositionEntity implements Position, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private double x;

    @Column(nullable = false)
    private double y;

    @Column(nullable = false)
    private double z;

    @Column(nullable = false)
    private float yaw;

    @Column(nullable = false)
    private float pitch;

    public PositionEntity() {
    }

    public PositionEntity(double x, double y, double z, float yaw, float pitch) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public PositionEntity(@NotNull Position position) {
        this(position.getX(), position.getY(), position.getZ(), position.getYaw(), position.getPitch());
    }
}
