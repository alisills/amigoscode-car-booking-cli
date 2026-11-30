package com.ali.car;

import com.ali.user.User;

import java.util.Objects;
import java.util.UUID;

public class CarService {
    private final CarDao carDao;
    
    // Pass the DAO into the service
    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public Car[] getCars() {
        return carDao.getCars();
    }

    public Car getCarById(UUID id) {
        Objects.requireNonNull(id, "carId");
        Car matchingCar = carDao.findCarById(id);
        if (matchingCar == null) {
            throw new IllegalArgumentException("Sorry. There is no match for " + id);
        }
        return matchingCar;
    }
    
}
