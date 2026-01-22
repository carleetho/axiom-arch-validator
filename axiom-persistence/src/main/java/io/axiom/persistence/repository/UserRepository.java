package io.axiom.persistence.repository;

import io.axiom.persistence.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data repository for User entities.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a user by username.
     *
     * @param username username
     * @return optional user
     */
    Optional<User> findByUsername(String username);

    /**
     * Finds a user by email.
     *
     * @param email email address
     * @return optional user
     */
    Optional<User> findByEmail(String email);
}
