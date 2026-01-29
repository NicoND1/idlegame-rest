package net.reluxa.myfarm.rest.server.resource.offer;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import net.reluxa.myfarm.resource.offer.ResourceOfferRestriction;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import org.hibernate.annotations.SQLRestriction;

import java.sql.Timestamp;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_offer_restrictions")
@SQLRestriction("expiry >= CURRENT_TIMESTAMP")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
public class ResourceOfferRestrictionEntity implements ResourceOfferRestriction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, fetch = FetchType.LAZY)
    private ProfileEntity profile;

    @ManyToOne
    private ResourceEntity resource;

    @Column(nullable = false)
    private int consumedAmount;

    @Column(nullable = false)
    private Timestamp expiry;
}
