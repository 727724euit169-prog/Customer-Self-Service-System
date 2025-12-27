package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo repo;

    public UserRoleMapping save(UserRoleMapping m) {
        return repo.save(m);
    }

    public List<UserRoleMapping> findAll() {
        return repo.findAll();
    }

    public UserRoleMapping findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<UserRoleMapping> findByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    public UserRoleMapping findByUserIdAndRoleId(Long userId, Long roleId) {
        return repo.findByUserIdAndRoleId(userId, roleId);
    }
}
