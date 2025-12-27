package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserAccount;

public interface UserAccountService {
    UserAccount createUser(UserAccount user);
    List<UserAccount> getAllUsers();
    UserAccount getUserById(Long id);
    UserAccount updateUser(Long id, UserAccount user);
    void deleteUser(Long id);
}
