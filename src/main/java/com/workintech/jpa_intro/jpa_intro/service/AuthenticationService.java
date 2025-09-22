package com.workintech.jpa_intro.jpa_intro.service;

import com.workintech.jpa_intro.jpa_intro.entity.user.AppUser;
import com.workintech.jpa_intro.jpa_intro.entity.user.Role;
import com.workintech.jpa_intro.jpa_intro.repository.user.AppUserRepository;
import com.workintech.jpa_intro.jpa_intro.repository.user.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthenticationService {

    private final AppUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthenticationService(AppUserRepository userRepository,
                                 RoleRepository roleRepository,
                                 PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser register(String fullName, String email, String password) {
        // Şifre encode edilir
        String encodedPassword = passwordEncoder.encode(password);

        // Rol veritabanında yoksa Optional kontrolüyle ya oluşturulur ya da exception fırlatılır
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found: ROLE_USER"));

        // AppUser nesnesi oluşturulur
        AppUser newUser = new AppUser();
        newUser.setUsername(email);
        newUser.setPassword(encodedPassword);
        newUser.setEnabled(true);
        newUser.setRoles(Set.of(userRole));

        // Kullanıcı veritabanına kaydedilir
        return userRepository.save(newUser);
    }
}
