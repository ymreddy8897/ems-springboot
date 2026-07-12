package com.comviva.ems.repository;

import com.comviva.ems.entity.Role;
import com.comviva.ems.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    /**
     * Find role by name.
     *
     * @param roleType role
     * @return Optional<Role>
     */
    Optional<Role> findByName(RoleType roleType);

}
