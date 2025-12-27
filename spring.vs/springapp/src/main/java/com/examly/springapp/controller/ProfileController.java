package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService service;

    @PostMapping
    public ResponseEntity<Profile> add(@RequestBody Profile p) {
        return new ResponseEntity<>(service.save(p), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Profile> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Profile getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Profile update(@PathVariable Long id, @RequestBody Profile p) {
        Profile existing = service.findById(id);
        existing.setFirstName(p.getFirstName());
        existing.setLastName(p.getLastName());
        existing.setAddress(p.getAddress());
        existing.setDob(p.getDob());
        existing.setGender(p.getGender());
        return service.save(existing);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Profile>> getByName(@PathVariable String name) {
        return ResponseEntity.ok(service.findByName(name));
    }

    @GetMapping("/search/{name}/{address}")
    public ResponseEntity<List<Profile>> searchByNameAndAddress(
            @PathVariable String name,
            @PathVariable String address) {

        return ResponseEntity.ok(service.findByNameAndAddress(name, address));
    }
}
