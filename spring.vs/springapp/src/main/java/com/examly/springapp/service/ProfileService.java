package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepo repo;

    public Profile save(Profile p) {
        return repo.save(p);
    }

    public List<Profile> findAll() {
        return repo.findAll();
    }

    public Profile findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Profile> findByName(String name) {
        return repo.findByFirstName(name);
    }

    public List<Profile> findByNameAndAddress(String name, String address) {
        return repo.findByFirstNameAndAddress(name, address);
    }
}
