package com.ali.booking;

import java.util.Arrays;
import java.util.UUID;

public class CarBookingDao {
    private static CarBooking[] carBooking = new CarBooking[0];
    
    // Expands booking
    public void saveBooking(CarBooking singleBooking) {
        if (singleBooking == null) {
            throw new IllegalArgumentException ("Booking is required");
        }
        carBooking = Arrays.copyOf(carBooking, carBooking.length + 1);
        carBooking[carBooking.length - 1] = singleBooking;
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

    public CarBooking[] getBookings() {
        return carBooking.clone();
    }

    public boolean deleteBooking (UUID id) {
        for (int i = 0; i < carBooking.length; i++) {
            if (carBooking[i] == null) {
                continue;
            }
            if (carBooking[i].getId().equals(id)) {
                CarBooking[] remainingBookings = new CarBooking[carBooking.length - 1];
                System.arraycopy(carBooking, 0, remainingBookings, 0, i);
                System.arraycopy(carBooking, i + 1, remainingBookings, i, carBooking.length - i - 1);
                carBooking = remainingBookings;
                return true;
            }
        }
        return false;
    }
}
