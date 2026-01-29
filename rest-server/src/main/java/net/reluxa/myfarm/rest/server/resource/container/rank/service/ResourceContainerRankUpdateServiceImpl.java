package net.reluxa.myfarm.rest.server.resource.container.rank.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceContainerRankUpdateServiceImpl implements ResourceContainerRankUpdateService {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void update(@NotNull UUID resourceContainerId) {
        StoredProcedureQuery query = this.entityManager
            .createStoredProcedureQuery("RefreshContainerRanks")
            .registerStoredProcedureParameter(1, UUID.class, ParameterMode.IN)
            .setParameter(1, resourceContainerId);

        boolean execute = query.execute();
        log.debug("Executed stored procedure RefreshContainerRanks for resourceContainerId {}: {}", resourceContainerId, execute);
    }
}
