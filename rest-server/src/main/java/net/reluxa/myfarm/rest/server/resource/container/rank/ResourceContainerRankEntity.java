package net.reluxa.myfarm.rest.server.resource.container.rank;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.reluxa.myfarm.resource.container.rank.ResourceContainerRank;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "resource_container_rank")
@Getter
@Setter
@NoArgsConstructor
public class ResourceContainerRankEntity implements ResourceContainerRank {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "resource_container_id", nullable = false)
    private UUID resourceContainerId;

    @Column(name = "resource_entry_id", nullable = false)
    private UUID resourceEntryId;

    @Column(name = "resource_id", nullable = false)
    private UUID resourceId;

    @Column(nullable = false)
    private int amount;

    @Column(name = "global_rank", nullable = false)
    private int globalRank;

    @Column(name = "total_global_entries", nullable = false)
    private int totalGlobalEntries;

    @Column(name = "relative_global_rank", nullable = false, precision = 5, scale = 4)
    private BigDecimal relativeGlobalRank;

    @Column
    private Date lastUpdated;

    public boolean requiresUpdate() {
        if (this.lastUpdated == null) {
            return true;
        }

        long time = this.lastUpdated.getTime();
        long now = System.currentTimeMillis();
        return now - time >= TimeUnit.MINUTES.toMillis(2);
    }
}
