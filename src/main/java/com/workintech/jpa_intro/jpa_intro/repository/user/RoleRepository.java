package com.workintech.jpa_intro.jpa_intro.repository.user;

import com.workintech.jpa_intro.jpa_intro.entity.user.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);
}
