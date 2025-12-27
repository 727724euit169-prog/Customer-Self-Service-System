package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleService {

    @Autowired
    private RoleRepo roleRepo;

    public Role save(Role role) {
        return roleRepo.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepo.findAll();
    }

    public Role getRoleById(Long id) {
        return roleRepo.findById(id).orElse(null);
    }

    public Role updateRole(Long id, Role role) {
        Role existing = getRoleById(id);
        if (existing != null) {
            existing.setRoleName(role.getRoleName());
            return roleRepo.save(existing);
        }
        return null;
    }

    public Page<Role> getRolesWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return roleRepo.findAll(pageable);
    }
}
