package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.User;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserServiceImpl implements UserService {
    private final Map<String, User> users = new HashMap<>();

    @Override
    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    @Override
    public User getUserById(String id) {
        return users.get(id);
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    @Override
    public void updateUser(String id, User user) {
        users.put(id, user);
    }

    @Override
    public void deleteUser(String id) {
        users.remove(id);
    }
}
