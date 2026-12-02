package com.ali.booking;

import java.util.Arrays;
import java.util.UUID;

public class CarBookingDao {
    private CarBooking[] bookings = new CarBooking[2];
    private int bookingCount = 0;
    
    public void saveBooking(CarBooking singleBooking) {
        if (singleBooking == null) {
            throw new IllegalArgumentException ("Booking is required");
        }
        if (bookingCount == bookings.length) {
            bookings = Arrays.copyOf(bookings, bookings.length * 2);
        }
        bookings[bookingCount++] = singleBooking;
    }
    
    public CarBooking[] getBookings() {
        return Arrays.copyOf(bookings, bookingCount);
    }
    public CarBooking[] getBookingsByUserId(UUID id) {
        int matchCount = 0;
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getUser().getId().equals(id)) {
                matchCount++;
            }
        }
        CarBooking[] matchingBookings = new CarBooking[matchCount];
        int resultIndex = 0;
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getUser().getId().equals(id)) {
                matchingBookings[resultIndex] = bookings[i];
                resultIndex++;
            }
        }
        return matchingBookings;
    }

    public boolean cancelBooking(UUID id) {
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getId().equals(id)) {
                if (bookings[i].getStatus().equals(BookingStatus.CANCELLED)) {
                    throw new IllegalArgumentException("Booking is already cancelled");
                }
                bookings[i].setStatus(BookingStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
