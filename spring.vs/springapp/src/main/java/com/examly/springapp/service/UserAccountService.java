package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountService {

    @Autowired
    private UserAccountRepo repo;

    public UserAccount save(UserAccount user) {
        return repo.save(user);
    }
}
