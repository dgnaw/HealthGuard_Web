package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.UserResponseDTO;
import com.project.Diagnose.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/users")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class AdminUserController {

    private final AdminUserService adminUserService;

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {

        Page<UserResponseDTO> users = adminUserService.getAllUsers(page, size, keyword);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(adminUserService.getUserById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<UserResponseDTO> updateUserStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> statusUpdate) {

        Boolean isActive = statusUpdate.get("isActive");

        UserResponseDTO updatedUser = adminUserService.updateUserStatus(id, isActive);
        return ResponseEntity.ok(updatedUser);
    }

    @PutMapping("/{id}/role/{roleId}")
    public ResponseEntity<UserResponseDTO> changeUserRole(
            @PathVariable Long id,
            @PathVariable Long roleId) {

        UserResponseDTO updatedUser = adminUserService.changeUserRole(id, roleId);
        return ResponseEntity.ok(updatedUser);
    }
}
