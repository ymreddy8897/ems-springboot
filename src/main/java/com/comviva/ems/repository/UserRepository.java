package com.comviva.ems.repository;

import com.comviva.ems.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    /**
     * Find user by username.
     *
     * @param username username
     * @return Optional<User>
     */
    Optional<User> findByUsername(String username);

    /**
     * Find user by email.
     *
     * @param email email
     * @return Optional<User>
     */
    Optional<User> findByEmail(String email);

    /**
     * Check username exists.
     *
     * @param username username
     * @return boolean
     */
    boolean existsByUsername(String username);

    /**
     * Check email exists.
     *
     * @param email email
     * @return boolean
     */
    boolean existsByEmail(String email);
}
