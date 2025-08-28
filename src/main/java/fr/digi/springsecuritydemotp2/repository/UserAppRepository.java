package fr.digi.springsecuritydemotp2.repository;

import fr.digi.springsecuritydemotp2.entity.UserAppEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAppRepository extends JpaRepository<UserAppEntity, Long> {
    Optional<UserAppEntity> findByUsername(String username);

    boolean existsByUsername(String username);
}