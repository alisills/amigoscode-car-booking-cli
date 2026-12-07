package com.ali.user;

import java.util.UUID;

public class UserArrayDataAccessService implements UserDao {
    private static final User[] users;

    static {
        users = new User[] {
                new User(UUID.fromString("8ca51d2b-aaaf-4bf2-834a-e02964e10fc3"), "James"),
                new User(UUID.fromString("b10d126a-3608-4980-9f9c-aa179f5cebc3"), "Joe")
        };
    }

    public User findUserById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("User ID is required");
        }
        for (User user : users) {
            if (id.equals(user.getId())) {
                return user;
            }
        }
        return null;
    }

    public User[] getUsers() {
        return users.clone();
    }
}
