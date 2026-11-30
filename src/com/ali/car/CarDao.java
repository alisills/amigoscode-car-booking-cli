package com.ali.car;

import com.ali.user.User;

import java.math.BigDecimal;
import java.util.UUID;


// Data Access Object
public class CarDao {
    private static final Car[] cars;
    
    static {
        cars = new Car[] {
                new Car(UUID.fromString("bfcb7401-0828-4744-a749-56afdcd6fe5b"), "1",
                    BigDecimal.valueOf(80), Brand.TOYOTA, true), 
                new Car(UUID.fromString("5bb646df-a888-495f-ab3b-b9c92289da4a"), "2",
                            BigDecimal.valueOf(150), Brand.TESLA, true),
                new Car(UUID.fromString("dbc61b33-ee53-4608-a190-ea2c050bcb22"), "3",
                            BigDecimal.valueOf(155), Brand.MERCEDES, false),
                new Car(UUID.fromString("92845ab1-d5ab-4576-98ce-fa899c2010b5"), "4",
                            BigDecimal.valueOf(95), Brand.AUDI, false),    
        };
    }
    
    public Car findCarById(UUID id) {
        Car matchingCar = null;
        if (id == null) {
            throw new IllegalArgumentException("Car does not exist");
        }
        for (Car car : cars) {
            if (id.equals(car.getId())) {
                matchingCar = car;
                break;
            }
        }
        return matchingCar;
    }
    
    public Car[] getCars() {
        return cars.clone();
    }
            
}
