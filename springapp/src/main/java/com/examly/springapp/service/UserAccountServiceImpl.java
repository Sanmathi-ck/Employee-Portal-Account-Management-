package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountRepo userAccountRepo;

    @Override
    public UserAccount createUser(UserAccount user) {
        return userAccountRepo.save(user);
    }

    @Override
    public List<UserAccount> getAllUsers() {
        return userAccountRepo.findAll();
    }

    @Override
    public UserAccount getUserById(Long id) {
        return userAccountRepo.findById(id).orElse(null);
    }

    @Override
    public UserAccount updateUser(Long id, UserAccount user) {
        user.setId(id);
        return userAccountRepo.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userAccountRepo.deleteById(id);
    }
}
