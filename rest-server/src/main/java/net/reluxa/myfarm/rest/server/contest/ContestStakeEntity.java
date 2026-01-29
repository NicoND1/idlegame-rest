package net.reluxa.myfarm.rest.server.contest;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.contest.ContestStake;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "contest_stake")
@Data
@NoArgsConstructor
public class ContestStakeEntity implements ContestStake {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @OneToOne
    private ResourceStakeEntity resourceStake;
}
