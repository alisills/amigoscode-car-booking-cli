package com.ali.booking;

import java.util.UUID;

// Data Access Object
public class CarBookingDao {
    private final CarBooking[] carBooking;
    public CarBookingDao(int capacity) {
        carBooking = new CarBooking[capacity]; 
    }
    
    // Check to see if there is empty space
    public void save(CarBooking singleBooking) {
        if (singleBooking == null) {
            throw new IllegalArgumentException ("That is an invalid input");
        }
        for (int i = 0; i < carBooking.length; i++) {
            if (carBooking[i] == null) {
               carBooking[i] = singleBooking;
               return;
            }
        }
        throw new RuntimeException("Sorry it is full");
    }
    
    public CarBooking findBookingById(UUID id) {
        for (int i = 0; i < carBooking.length; i++) {
            if (carBooking[i] == null) {
                continue;
            }
            if (carBooking[i].getId().equals(id)) {
                return carBooking[i];
            }
        }
        return null;
    }

    public CarBooking[] getCarBookings() {
        return carBooking.clone();
    }

    public boolean deleteBooking (UUID id) {
        for (int i = 0; i < carBooking.length; i++) {
            if (carBooking[i] == null) {
                continue;
            }
            if (carBooking[i].getId().equals(id)) {
                carBooking[i] = null;
                return true;
            }
        }
        return false;
    }
}
