package com.ali.booking;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.UUID;

public class CarBookingFileDataAccessService implements CarBookingDao {

    private final String filePath;

    public CarBookingFileDataAccessService(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void saveBooking(CarBooking booking) {
        CarBooking[] carBookings = getBookings();
        CarBooking[] updatedBookings = Arrays.copyOf(carBookings, carBookings.length + 1);
        updatedBookings[carBookings.length] = booking;
        writeBookings(updatedBookings);
    }

    @Override
    public void deleteBooking(UUID bookingId) {
        CarBooking[] carBookings = getBookings();
        for (int i = 0; i < carBookings.length; i++) {
            if (carBookings[i].getId().equals(bookingId)) {
                CarBooking[] remainingBookings = new CarBooking[carBookings.length - 1];
                int resultIndex = 0;
                for (int j = 0; j < carBookings.length; j++) {
                    if (j != i) {
                        remainingBookings[resultIndex] = carBookings[j];
                        resultIndex++;
                    }
                }
                writeBookings(remainingBookings);
                return;
            }
        }
    }
    
    private void writeBookings(CarBooking[] bookings) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(filePath))) {
            output.writeObject(bookings);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write bookings", e);
        }
    }

    public CarBooking[] getBookings() {
        if (Files.notExists(Path.of(filePath))) {
            return new CarBooking[0];
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            CarBooking[] obj = (CarBooking[]) in.readObject();
            return obj;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read file", e);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Could not load a class required to read saved bookings", e);
        }
    }
    
    @Override
    public CarBooking findBookingById(UUID bookingId) {
        for (CarBooking carBooking : getBookings()) {
            if (carBooking.getId().equals(bookingId)) {
                return carBooking;
            }
        }
        return null;
    }
    
}
