package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.User;
import java.util.List;

public interface UserService {
    void addUser(User user);
    User getUserById(String id);
    List<User> getAllUsers();
    void updateUser(String id, User user);
    void deleteUser(String id);
}
