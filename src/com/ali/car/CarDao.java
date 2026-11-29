package com.ali.car;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.UUID;


// Data Access Object
public class CarDao {
    private static final Car[] cars;
    
    static {
        cars = new Car[] {
                new Car(UUID.fromString("bfcb7401-0828-4744-a749-56afdcd6fe5b"), "1",
                    BigDecimal.valueOf(80), Brand.Audi, true), 
                new Car(UUID.fromString("5bb646df-a888-495f-ab3b-b9c92289da4a"), "2",
                            BigDecimal.valueOf(150), Brand.Aston_Martin, false),
                new Car(UUID.fromString("dbc61b33-ee53-4608-a190-ea2c050bcb22"), "3",
                            BigDecimal.valueOf(155), Brand.Bentley, false),    
        };
    }
    
    public Car[] getLot() {
        return cars;
    }

    public String getBrand() {
        return Arrays.toString(Brand.values());
    }
            
}
