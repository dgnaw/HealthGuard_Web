package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.LoginRequestDTO;
import com.project.Diagnose.entity.dto.RegisterRequestDTO;
import com.project.Diagnose.entity.dto.UserResponseDTO;
import com.project.Diagnose.entity.model.Patient;
import com.project.Diagnose.entity.model.Role;
import com.project.Diagnose.entity.model.User;
import com.project.Diagnose.repository.PatientRepository;
import com.project.Diagnose.repository.RoleRepository;
import com.project.Diagnose.repository.UserRepository;
import com.project.Diagnose.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// UC01: Đăng nhập/Đăng ký
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PatientRepository patientRepository;

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @Transactional
    public UserResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại!");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng!");
        }

        Role userRole = roleRepository.findByRoleName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Lỗi hệ thống: Không tìm thấy quyền ROLE_USER"));

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setRole(userRole);
        newUser.setIsActive(true);

        newUser.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(newUser);

        Patient newPatient = new Patient();
        newPatient.setUser(savedUser);
        newPatient.setFullName(request.getUsername());
        patientRepository.save(newPatient);

        UserResponseDTO response = new UserResponseDTO();
        response.setId(savedUser.getId());
        response.setUsername(savedUser.getUsername());
        response.setEmail(savedUser.getEmail());
        response.setRoleName(savedUser.getRole().getRoleName());
        response.setIsActive(savedUser.getIsActive());
        response.setCreatedAt(savedUser.getCreatedAt());
        return response;
    }

    public String login(LoginRequestDTO request) {
        // Nhờ AuthenticationManager của Spring Security lo việc kiểm tra password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmailOrUsername(),
                        request.getPassword()
                )
        );

        // Lưu thông tin người dùng vào Context
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Sinh JWT Token
        return jwtUtils.generateJwtToken(authentication);
    }
}

