package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserRoleMapping;

public interface UserRoleMappingService {
    UserRoleMapping addUserRoleMapping(UserRoleMapping mapping);
    List<UserRoleMapping> getAllUserRoleMappings();
    UserRoleMapping getUserRoleMappingById(Long id);
    UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping mapping);
    void deleteUserRoleMapping(Long id);
    List<UserRoleMapping> getUserRoleMappingsByUserId(Long userId);
    UserRoleMapping getUserRoleMappingByUserIdAndRoleId(Long userId, Long roleId);
}
