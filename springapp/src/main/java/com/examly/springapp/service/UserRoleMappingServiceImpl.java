package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping addUserRoleMapping(UserRoleMapping mapping) {
        return userRoleMappingRepo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAllUserRoleMappings() {
        return userRoleMappingRepo.findAll();
    }

    @Override
    public UserRoleMapping getUserRoleMappingById(Long id) {
        return userRoleMappingRepo.findById(id).orElse(null);
    }

    @Override
    public UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping mapping) {
        mapping.setId(id);
        return userRoleMappingRepo.save(mapping);
    }

    @Override
    public void deleteUserRoleMapping(Long id) {
        userRoleMappingRepo.deleteById(id);
    }

    @Override
    public List<UserRoleMapping> getUserRoleMappingsByUserId(Long userId) {
        return userRoleMappingRepo.findByUserId(userId);
    }

    @Override
    public UserRoleMapping getUserRoleMappingByUserIdAndRoleId(Long userId, Long roleId) {
        return userRoleMappingRepo.findByUserIdAndRoleId(userId, roleId).orElse(null);
    }
}
