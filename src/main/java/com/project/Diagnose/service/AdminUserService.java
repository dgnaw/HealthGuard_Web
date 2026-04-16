package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.UserResponseDTO;
import com.project.Diagnose.entity.model.Role;
import com.project.Diagnose.entity.model.User;
import com.project.Diagnose.mapper.UserMapper;
import com.project.Diagnose.repository.RoleRepository;
import com.project.Diagnose.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

//UC06: Quản lý tài khoản
@Service
@RequiredArgsConstructor
public class AdminUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    public Page<UserResponseDTO> getAllUsers(int page, int size, String keyword){
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage;

        if (keyword != null && !keyword.trim().isEmpty()){
            userPage = userRepository.findByUsernameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword, pageable);
        }else{
            userPage = userRepository.findAll(pageable);
        }
        return userPage.map(userMapper::toDTO);
    }

    public UserResponseDTO getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng có ID: " + id));
        return userMapper.toDTO(user);
    }

    // Hàm khóa/mở tài khoản (soft delete)
    @Transactional
    public UserResponseDTO updateUserStatus(Long userId, Boolean isActive) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));

        // Cập nhật đúng cái trạng thái được gửi lên
        user.setIsActive(isActive);

        User updatedUser = userRepository.save(user);
        return userMapper.toDTO(updatedUser);
    }

    // Thay đổi quyền
    @Transactional
    public UserResponseDTO changeUserRole(Long userId, Long roleId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));

        Role newRole = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + roleId));

        user.setRole(newRole);

        User updatedUser = userRepository.save(user);
        return userMapper.toDTO(updatedUser);
    }
}
