package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService service;

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping m) {
        return new ResponseEntity<>(service.save(m), HttpStatus.CREATED);
    }

    @GetMapping
    public List<UserRoleMapping> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public UserRoleMapping getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public UserRoleMapping update(@PathVariable Long id, @RequestBody UserRoleMapping m) {
        m.setId(id);
        return service.save(m);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> list = service.findByUserId(userId);
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(
            @PathVariable Long userId,
            @PathVariable Long roleId) {

        UserRoleMapping m = service.findByUserIdAndRoleId(userId, roleId);
        return ResponseEntity.ok(m);
    }
}
