package com.ali.user;

import java.util.Objects;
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
        Objects.requireNonNull(id, "userId");
        User matchingUser = userDao.findUserById(id);
        if (matchingUser == null) {
            throw new IllegalArgumentException("Sorry. There is no match for " + id);
        }
        return matchingUser;
    }
}
