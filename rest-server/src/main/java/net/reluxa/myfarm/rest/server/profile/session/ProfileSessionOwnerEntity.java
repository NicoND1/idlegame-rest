package net.reluxa.myfarm.rest.server.profile.session;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.data.identifiable.Identifiable;
import net.reluxa.myfarm.profile.session.ProfileSessionOwner;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "profile_session_owner")
@Getter
@Setter
@NoArgsConstructor
public class ProfileSessionOwnerEntity implements ProfileSessionOwner, Identifiable, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Column(nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private UUID serviceId;

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof ProfileSessionOwnerEntity that)) return false;

        return getServiceName().equals(that.getServiceName()) && getServiceId().equals(that.getServiceId());
    }

    @Override
    public int hashCode() {
        int result = getServiceName().hashCode();
        result = 31 * result + getServiceId().hashCode();
        return result;
    }
}
