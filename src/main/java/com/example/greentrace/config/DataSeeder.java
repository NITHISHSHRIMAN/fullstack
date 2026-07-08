package com.example.greentrace.config;

import com.example.greentrace.entity.SystemUser;
import com.example.greentrace.repository.SystemUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private SystemUserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) {

        if (repository.findByEmail("admin@greentrace.com").isEmpty()) {

            SystemUser admin = new SystemUser();

            admin.setEmail("admin@greentrace.com");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRole("ROLE_SYSTEM_GOVERNOR");

            repository.save(admin);
        }
    }
}