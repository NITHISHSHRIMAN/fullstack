package com.example.greentrace.services;

import com.example.greentrace.dto.AuthRequestDTO;
import com.example.greentrace.dto.AuthResponseDTO;
import com.example.greentrace.dto.RegisterDTO;
import com.example.greentrace.entity.SystemUser;
import com.example.greentrace.repository.SystemUserRepository;
import com.example.greentrace.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private SystemUserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    public AuthResponseDTO register(RegisterDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        SystemUser user = new SystemUser();
        user.setName(dto.getOrgName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        repository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponseDTO(
                token,
                user.getEmail(),
                user.getRole(), null
        );
    }

    // Login
    public AuthResponseDTO login(AuthRequestDTO dto) {

        SystemUser user = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponseDTO(
                token,
                user.getEmail(),
                user.getRole(), null
        );
    }

    // Save User
    public SystemUser saveUser(SystemUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    // Get All Users
    public List<SystemUser> getAllUsers() {
        return repository.findAll();
    }

    // Get User By Id
    public Optional<SystemUser> getUserById(Long id) {
        return repository.findById(id);
    }

    // Get User By Email
    public Optional<SystemUser> getUserByEmail(String email) {
        return repository.findByEmail(email);
    }

    // Delete User
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}