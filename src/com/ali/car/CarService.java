package com.ali.car;

import java.util.UUID;

public class CarService {
    private final CarDao carDao;
    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public Car[] getCars() {
        return carDao.getCars();
    }

    public Car getCarById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Car ID is required.");
        }
        Car matchingCar = carDao.findCarById(id);
        if (matchingCar == null) {
            throw new IllegalArgumentException("No car found with id " + id);
        }
        return matchingCar;
    }
    
}
