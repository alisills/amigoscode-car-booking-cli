package com.ali.car;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Car implements java.io.Serializable {
    private final UUID id;
    private final String regNumber;
    private final BigDecimal rentalPricePerDay;
    private final Brand brand;
    private final boolean isElectric;

    public Car(UUID id, String regNumber, BigDecimal rentalPricePerDay, Brand brand, 
               boolean isElectric) {
        Objects.requireNonNull(id, "Id is required.");
        this.id = id;
        Objects.requireNonNull(regNumber, "A register number is required.");
        this.regNumber = regNumber;
        Objects.requireNonNull(rentalPricePerDay, "Rental price per day is required.");
        if (rentalPricePerDay.signum() <= 0) {
            throw new IllegalArgumentException("The rental price must be positive " + rentalPricePerDay);
        }
        this.rentalPricePerDay = rentalPricePerDay;
        Objects.requireNonNull(brand, "A brand is required.");
        this.brand = brand;
        this.isElectric = isElectric;
    }
    
    public UUID getId() {
        return id;
    }

    public String getRegNumber() { return regNumber; }

    public BigDecimal getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public Brand getBrand() { return brand; }

    public boolean isElectric() {
        return isElectric;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", regNumber='" + regNumber + '\'' +
                ", rentalPricePerDay=" + rentalPricePerDay +
                ", brand=" + brand +
                ", isElectric=" + isElectric +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return isElectric == car.isElectric && Objects.equals(id, car.id) 
                && Objects.equals(regNumber, car.regNumber) 
                && Objects.equals(rentalPricePerDay, car.rentalPricePerDay) 
                && brand == car.brand;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, regNumber, rentalPricePerDay, brand, isElectric);
    }
}

