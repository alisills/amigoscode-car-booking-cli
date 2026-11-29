package com.ali.car;

import java.util.Arrays;

public class CarService {
    private final CarDao carDao;
    
    // Pass the DAO into the service
    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public int registerNewCar(Car car) {
        if (car != null) {
            IO.println("Okay new car...");
        }
        return 1;
    }
    
    /*public Car electricCars(Car car) {
        if (car.isElectric()) {
            return car;
        }
    }*/
    
}
