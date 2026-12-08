package com.ali.car;

import com.ali.booking.CarBooking;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class CarFileDataAccessService implements CarDao {

    private final String filePath;

    private void writeCars(Car[] bookings) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(filePath))) {
            output.writeObject(bookings);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write bookings", e);
        }
    }
    
    public CarFileDataAccessService(String filePath, Car[] seedCars) {
        this.filePath = filePath;
        if (Files.notExists(Path.of(filePath))) {
            writeCars(seedCars);
        }
    }

    public Car findCarById(UUID id) {
        Car matchingCar = null;
        if (id == null) {
            throw new IllegalArgumentException("Car ID is required");
        }
        for (Car car : getCars()) {
            if (id.equals(car.getId())) {
                matchingCar = car;
                break;
            }
        }
        return matchingCar;
    }

    public Car[] getCars() {
        if (Files.notExists(Path.of(filePath))) {
            return new Car[0];
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            Car[] obj = (Car[]) in.readObject();
            return obj;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read file", e);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Could not load a class required to read saved bookings", e);
        }
    }
}
