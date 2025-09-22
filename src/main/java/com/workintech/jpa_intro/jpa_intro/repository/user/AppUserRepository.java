package com.workintech.jpa_intro.jpa_intro.repository.user;

import com.workintech.jpa_intro.jpa_intro.entity.user.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    // Spring Security için kullanılır
    Optional<AppUser> findByUsername(String username);
}
