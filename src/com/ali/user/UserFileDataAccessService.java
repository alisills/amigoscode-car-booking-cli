package com.ali.user;

import com.ali.car.Car;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class UserFileDataAccessService implements UserDao {
    
    private final String filePath;

    private void writeUsers(User[] bookings) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(filePath))) {
            output.writeObject(bookings);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write bookings", e);
        }
    }
    
    public UserFileDataAccessService(String filePath, User[] seedUsers) {
        this.filePath = filePath;
        if (Files.notExists(Path.of(filePath))) {
            writeUsers(seedUsers);
        }
    }

    public User[] getUsers() {
        if (Files.notExists(Path.of(filePath))) {
            return new User[0];
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            User[] obj = (User[]) in.readObject();
            return obj;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read file", e);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Could not load a class required to read saved bookings", e);
        }
    }

    public User findUserById(UUID id) {
        User matchingUser = null;
        if (id == null) {
            throw new IllegalArgumentException("User ID is required");
        }
        for (User user : getUsers()) {
            if (id.equals(user.getId())) {
                matchingUser = user;
                break;
            }
        }
        return matchingUser;
    }
}
