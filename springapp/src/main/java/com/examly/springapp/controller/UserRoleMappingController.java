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
    private UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> addMapping(@RequestBody UserRoleMapping mapping) {
        return new ResponseEntity<>(userRoleMappingService.addUserRoleMapping(mapping), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllMappings() {
        return ResponseEntity.ok(userRoleMappingService.getAllUserRoleMappings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getMappingById(@PathVariable Long id) {
        return ResponseEntity.ok(userRoleMappingService.getUserRoleMappingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateUserRoleMapping(@PathVariable Long id, @RequestBody UserRoleMapping mapping) {
        return ResponseEntity.ok(userRoleMappingService.updateUserRoleMapping(id, mapping));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(@PathVariable Long id) {
        userRoleMappingService.deleteUserRoleMapping(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getUserRoleMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> mappings = userRoleMappingService.getUserRoleMappingsByUserId(userId);
        if (mappings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(@PathVariable Long userId, @PathVariable Long roleId) {
        return ResponseEntity.ok(userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId, roleId));
    }
}
