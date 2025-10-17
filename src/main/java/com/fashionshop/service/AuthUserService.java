package com.fashionshop.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fashionshop.model.AuthUser;
import com.fashionshop.repository.AuthUserRepository;

@Service
public class AuthUserService {

    @Autowired
    private AuthUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean register(String username, String email, String password) {
        if (userRepository.existsByUsername(username) || userRepository.existsByEmail(email)) {
            return false;
        }

        AuthUser user = new AuthUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setActive(true);
        user.setSuperuser(false);
        user.setStaff(false);
        user.setFirstName(""); // ✅ Django allows blank
        user.setLastName("");  // ✅ Django allows blank
        user.setLastLogin(LocalDateTime.now()); // ✅ Required column
        user.setDateJoined(LocalDateTime.now());

        userRepository.save(user);
        return true;
    }

    public Optional<AuthUser> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
