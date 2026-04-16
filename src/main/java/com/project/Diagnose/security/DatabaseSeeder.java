package com.project.Diagnose.security;

import com.project.Diagnose.entity.model.Role;
import com.project.Diagnose.entity.model.User;
import com.project.Diagnose.repository.RoleRepository;
import com.project.Diagnose.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // 1. TẠO CÁC QUYỀN (ROLES) NẾU CHƯA CÓ
        Role userRole = roleRepository.findByRoleName("ROLE_USER").orElseGet(() -> {
            Role r = new Role();
            r.setRoleName("ROLE_USER");
            return roleRepository.save(r);
        });

        Role adminRole = roleRepository.findByRoleName("ROLE_ADMIN").orElseGet(() -> {
            Role r = new Role();
            r.setRoleName("ROLE_ADMIN");
            return roleRepository.save(r);
        });

        System.out.println("Đã kiểm tra và khởi tạo danh mục Roles thành công!");

        if (!userRepository.existsByUsername("admin")) {
            User superAdmin = new User();
            superAdmin.setUsername("admin");
            superAdmin.setEmail("admin@diagnose.com");
            superAdmin.setPassword(passwordEncoder.encode("123456"));
            superAdmin.setRole(adminRole);
            superAdmin.setIsActive(true);

            userRepository.save(superAdmin);
        }
    }
}