package com.manitech.studentlogin.controller;

import com.manitech.studentlogin.entity.User;
import com.manitech.studentlogin.entity.Subject;
import com.manitech.studentlogin.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Get all users
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = adminService.getAllUsers();
        users.forEach(u -> u.setPassword(null)); // don't expose passwords
        return ResponseEntity.ok(users);
    }

    // Get user by id
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = adminService.getUserById(id);
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    // Create a new user (admin can create student or admin by role field)
    @PostMapping("/users")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User saved = adminService.addUser(user);
        saved.setPassword(null);
        return ResponseEntity.ok(saved);
    }

    // Update user
    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updated = adminService.updateUser(id, user);
        updated.setPassword(null);
        return ResponseEntity.ok(updated);
    }

    // Delete user
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    // Get all subjects (for admin view)
    @GetMapping("/subjects")
    public ResponseEntity<List<Subject>> getAllSubjects() {
        List<Subject> subjects = adminService.getAllSubjects();
        return ResponseEntity.ok(subjects);
    }
}
