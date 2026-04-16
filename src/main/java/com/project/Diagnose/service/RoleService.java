package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.RoleDTO;
import com.project.Diagnose.entity.model.Role;
import com.project.Diagnose.mapper.RoleMapper;
import com.project.Diagnose.repository.RoleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


// Nằm trong UC06: Quản lý tài khoản
@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Transactional
    public RoleDTO createRole(RoleDTO request){
        // 1. Chuẩn hóa tên quyền trước
        String roleName = request.getRoleName().toUpperCase();
        if (!roleName.startsWith("ROLE_")){
            roleName = "ROLE_" + roleName;
        }

        if (roleRepository.findByRoleName(roleName).isPresent()){
            throw new RuntimeException("Quyền này đã tồn tại trong hệ thống!");
        }

        // 2. Cập nhật lại DTO với tên đã chuẩn hóa
        request.setRoleName(roleName);

        // 3. Tận dụng toEntity của Mapper (Nó sẽ tự động map cả Description)
        Role role = roleMapper.toEntity(request);

        Role savedRole = roleRepository.save(role);
        return roleMapper.toDTO(savedRole);
    }

    public List<RoleDTO> getAllRoles(){
        List<Role> roles = roleRepository.findAll();
        List<RoleDTO> roleDTOS = new ArrayList<>();
        for (Role role : roles){
            roleDTOS.add(roleMapper.toDTO(role));
        }
        return roleDTOS;
    }

    public RoleDTO getRoleById(Long id){
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với Id: " + id));
        return roleMapper.toDTO(role);
    }

    @Transactional
    public RoleDTO updateRole(Long id, RoleDTO request){
        Role existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với Id: " + id));

        // 1. Chuẩn hóa tên quyền mới
        String newRoleName = request.getRoleName().toUpperCase();
        if (!newRoleName.startsWith("ROLE_")){
            newRoleName = "ROLE_" + newRoleName;
        }

        if (!existingRole.getRoleName().equals(newRoleName) && roleRepository.findByRoleName(newRoleName).isPresent()){
            throw new RuntimeException("Tên quyền mới đã tồn tại!");
        }

        // 2. Cập nhật lại tên chuẩn vào DTO trước khi map
        request.setRoleName(newRoleName);

        // 3. Tận dụng updateEntityFromDTO của Mapper
        // Toàn bộ dữ liệu (kể cả description) từ request sẽ được đắp sang existingRole
        roleMapper.updateEntityFromDTO(request, existingRole);

        Role updatedRole = roleRepository.save(existingRole);
        return roleMapper.toDTO(updatedRole);
    }

    @Transactional
    public void deleteRole(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + id));

        if (role.getRoleName().equals("ROLE_ADMIN") || role.getRoleName().equals("ROLE_USER")) {
            throw new RuntimeException("Không được phép xóa các quyền mặc định của hệ thống!");
        }

        roleRepository.delete(role);
    }
}
