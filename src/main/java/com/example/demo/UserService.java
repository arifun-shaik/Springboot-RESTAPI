package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    // Create (POST)
    public User addUser(User user) {
        users.add(user);
        return user;
    }

    // Read (GET)
    public List<User> getAllUsers() {
        return users;
    }

    // Update (PUT)
    public User updateUser(int id, User newUser) {
        for (User u : users) {
            if (u.getId() == id) {
                u.setName(newUser.getName());
                return u;
            }
        }
        return null;
    }

    // Delete (DELETE)
    public String deleteUser(int id) {
        users.removeIf(u -> u.getId() == id);
        return "Deleted Successfully";
    }
}
