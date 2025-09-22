package com.workintech.jpa_intro.jpa_intro;

import com.workintech.jpa_intro.jpa_intro.entity.user.AppUser;
import com.workintech.jpa_intro.jpa_intro.entity.user.Role;
import com.workintech.jpa_intro.jpa_intro.repository.user.AppUserRepository;
import com.workintech.jpa_intro.jpa_intro.repository.user.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class AppStartupRunner implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AppStartupRunner(AppUserRepository userRepository,
                            RoleRepository roleRepository,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Eğer yoksa önce rolü ekle
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN", new HashSet<>())));

        // Kullanıcı oluştur
        if (userRepository.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEnabled(true);
            admin.setRoles(Set.of(adminRole));

            userRepository.save(admin);
            System.out.println("Admin kullanıcı oluşturuldu: admin / admin123");
        } else {
            System.out.println("Admin zaten mevcut.");
        }
    }
}
