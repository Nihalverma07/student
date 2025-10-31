package com.StudentPortal.Student.controller;

import com.StudentPortal.Student.dto.UserDTO;
import com.StudentPortal.Student.Entity.User;
import com.StudentPortal.Student.Entity.Student;
import com.StudentPortal.Student.Entity.Instructor;
import com.StudentPortal.Student.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers().stream()
            .map(user -> toUserDTO(user))
            .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable String id) {
        User user = userService.getUserById(id);
        return user != null ? toUserDTO(user) : null;
    }

    @PostMapping
    public void addUser(@RequestBody UserDTO userDTO) {
        User user = fromUserDTO(userDTO);
        userService.addUser(user);
    }

    @PutMapping("/{id}")
    public void updateUser(@PathVariable String id, @RequestBody UserDTO userDTO) {
        User user = fromUserDTO(userDTO);
        userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
    }

    private UserDTO toUserDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user instanceof Instructor ? "INSTRUCTOR" : user instanceof Student ? "STUDENT" : "USER");
    }

    private User fromUserDTO(UserDTO dto) {
        // Default to Student for demonstration; in real app, use role to decide
        return new Student(dto.getId(), null, dto.getUsername());
    }
}
