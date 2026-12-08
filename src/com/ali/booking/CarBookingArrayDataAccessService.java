package com.ali.booking;

import java.util.Arrays;
import java.util.UUID;

public class CarBookingArrayDataAccessService implements CarBookingDao{

    private CarBooking[] bookings = new CarBooking[2];
    private int bookingCount;
    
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

    public CarBooking findBookingById(UUID id) {
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getId().equals(id)) {
                return bookings[i];
            }
        }
        return null;
    }

    public void deleteBooking(UUID id) {
        for (int i = 0; i < bookingCount; i++) {
            if (bookings[i].getId().equals(id)) {
                for (int j = i + 1; j < bookingCount; j++) {
                    bookings[j - 1] = bookings[j];
                }
                bookingCount--;
                bookings[bookingCount] = null;
                return;
            }
        }
    }
}
