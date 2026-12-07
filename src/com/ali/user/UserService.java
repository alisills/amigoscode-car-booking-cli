package com.ali.user;

import java.util.UUID;

public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User[] getUsers() {
        return userDao.getUsers();
    }
    
    public User getUserById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("User ID is required.");
        }
        User matchingUser = userDao.findUserById(id);
        if (matchingUser == null) {
            throw new IllegalArgumentException("No user found with id " + id);
        }
        return matchingUser;
    }
}
