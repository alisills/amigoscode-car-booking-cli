package com.ali.booking;

enum BookingStatus {
    ACTIVE,
    CANCELLED,
    COMPLETED
}

// Data Access Object
public class CarBookingDao {
    private CarBooking[] carBooking;
    private String save;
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

    public CarBooking[] getCarBookings() {
        return carBooking;
    }
}
