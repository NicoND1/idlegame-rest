package net.reluxa.myfarm.rest.server.profile.session;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileSessionOwnerRepository extends JpaRepository<ProfileSessionOwnerEntity, UUID> {
}
