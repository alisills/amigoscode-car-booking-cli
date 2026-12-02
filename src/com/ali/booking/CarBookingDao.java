package com.ali.booking;

import java.util.Arrays;
import java.util.UUID;

public class CarBookingDao {
    private CarBooking[] carBooking = new CarBooking[2];
    private int bookingCount = 0;
    
    public void saveBooking(CarBooking singleBooking) {
        if (singleBooking == null) {
            throw new IllegalArgumentException ("Booking is required");
        }
        if (bookingCount == carBooking.length) {
            carBooking = Arrays.copyOf(carBooking, carBooking.length * 2);
        }
        carBooking[bookingCount++] = singleBooking;
    }
    
    public CarBooking findBookingById(UUID id) {
        for (int i = 0; i < bookingCount; i++) {
            if (carBooking[i].getId().equals(id)) {
                return carBooking[i];
            }
        }
        return null;
    }
    public CarBooking[] getBookings() {
        return Arrays.copyOf(carBooking, bookingCount);
    }
    public CarBooking[] getBookingsByUserId(UUID id) {
        int matchCount = 0;
        for (int i = 0; i < bookingCount; i++) {
            if (carBooking[i].getUser().getId().equals(id)) {
                matchCount++;
            }
        }
        CarBooking[] matchingBookings = new CarBooking[matchCount];
        int resultIndex = 0;
        for (int i = 0; i < bookingCount; i++) {
            if (carBooking[i].getUser().getId().equals(id)) {
                matchingBookings[resultIndex] = carBooking[i];
                resultIndex++;
            }
        }
        return matchingBookings;
    }

    public boolean cancelBooking(UUID id) {
        for (int i = 0; i < bookingCount; i++) {
            if (carBooking[i].getId().equals(id)) {
                if (carBooking[i].getStatus().equals(BookingStatus.CANCELLED))
                throw new IllegalArgumentException("Booking is already cancelled");
                carBooking[i].setStatus(BookingStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
