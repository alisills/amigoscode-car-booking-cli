package com.ali.car;

import java.util.Objects;
import java.util.UUID;

public class CarService {
    private final CarDao carDao;
    public CarService() {
        carDao = new CarDao();
    }

    public Car[] getCars() {
        return carDao.getCars();
    }

    public Car getCarById(UUID id) {
        Objects.requireNonNull(id, "Car ID is required.");
        Car matchingCar = carDao.findCarById(id);
        if (matchingCar == null) {
            throw new IllegalArgumentException("No car found with id " + id);
        }
        return matchingCar;
    }
    
}
