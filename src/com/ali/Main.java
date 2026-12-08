package com.ali;

import com.ali.booking.*;
import com.ali.car.Car;
import com.ali.car.CarArrayDataAccessService;
import com.ali.car.CarDao;
import com.ali.car.CarService;
import com.ali.user.UserArrayDataAccessService;
import com.ali.user.UserDao;
import com.ali.user.UserService;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;

public class Main {
    // Entry point
    static void main(String[] args) {
        CarBookingDao carBookingDao = new CarBookingFileDataAccessService("bookings.dat");
        // Dependencies
        CarDao carDao = new CarArrayDataAccessService();
        CarService carService = new CarService(carDao);
        
        UserDao userDao = new UserArrayDataAccessService();
        UserService userService = new UserService(userDao);
        
        CarBookingService carBookingService = new CarBookingService(carBookingDao, carService, userService);

        while (true) {
            IO.println("\n--- Main Menu --- \n");
            IO.println("1 - Book Car");
            IO.println("2 - Delete Booking");
            IO.println("3 - View All User Booked Cars");
            IO.println("4 - View All Bookings");
            IO.println("5 - View Available Cars");
            IO.println("6 - View Available Electric Cars");
            IO.println("7 - View All Users");
            IO.println("8 - Exit");

            String input = ask("Enter a choice (1-8): ");
            if (input.equals("8")) {
                break;
            }

            try {
                switch (input) {
                    case "1":
                        bookCar(userService, carService, carBookingService);
                        break;
                    case "2":
                        deleteBooking(carBookingService);
                        break;
                    case "3":
                        viewUserBookings(carBookingService);
                        break;
                    case "4":
                        viewAllBookings(carBookingService);
                        break;
                    case "5":
                        viewAvailableCars(carBookingService);
                        break;
                    case "6":
                        viewAvailableElectricCars(carBookingService);
                        break;
                    case "7":
                        viewUsers(userService);
                        break;
                    default:
                        IO.println("Please enter a number between 1 and 8");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                IO.println(e.getMessage());
            }
        }
    }

    // Input helpers
    private static String ask(String prompt) {
        String line = IO.readln(prompt);
        if (line == null) {
            IO.println("Input closed. Goodbye");
            System.exit(0);
        }
        return line.trim();
    }

    private static LocalDate askDate(String prompt) {
        String line2 = ask(prompt + "Input the date as YYYY-MM-DD. ex: 2026-12-01: ");
        try {
            return LocalDate.parse(line2);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date: " + line2 + ". Enter the date in YYYY-MM-DD format", e);
        }
    }
    
    private static UUID askUUID(String prompt) {
        String line = ask(prompt);
        try {
            return UUID.fromString(line);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID: " + line + ". Example: 8ca51d2b-aaaf-4bf2-834a-e02964e10fc3", e);
        }
    }
    
    private static void printAll(String emptyMessage, Object[] items) {
        if (items.length == 0) {
            IO.println(emptyMessage);
        }
        for (Object o : items) {
            IO.println(o);
        }
    }

    // Menu actions
    private static void bookCar(UserService userService, CarService carService, CarBookingService carBookingService) {
        viewUsers(userService);
        UUID userId = askUUID("Enter the user's ID: ");
        userService.getUserById(userId);
        viewAvailableCars(carBookingService);
        UUID carId = askUUID("Enter the car's ID: ");
        carService.getCarById(carId);
        LocalDate parsedPickupDate = askDate("When would you like to pick the car up?: ");
        LocalDate parsedReturnDate = askDate("When do you plan on returning the car?: ");
        CarBooking bookingConfirm = carBookingService.bookCar(userId, carId, parsedPickupDate, parsedReturnDate);
        IO.println("Your confirmation is as follows: " + bookingConfirm);
        IO.println("Your booking ID: " + bookingConfirm.getId());
    }

    private static void deleteBooking(CarBookingService carBookingService) {
        UUID bookingId = askUUID("What is the UUID for the booking that you would like to cancel? ");
        carBookingService.cancelBooking(bookingId);
        IO.println("Booking cancelled");
    }

    private static void viewUserBookings(CarBookingService carBookingService) {
        UUID userId = askUUID("What is your UUID?: ");
        CarBooking[] userBookings = carBookingService.getBookingsForUser(userId);
        printAll("The user has no bookings", userBookings);
    }

    private static void viewAllBookings(CarBookingService carBookingService) {
        CarBooking[] allBookings = carBookingService.getBookings();
        printAll("No bookings.", allBookings);
    }

    private static void viewAvailableCars(CarBookingService carBookingService) {
        Car[] allCars = carBookingService.getAvailableCars();
        printAll("No cars available", allCars);
    }

    private static void viewAvailableElectricCars(CarBookingService carBookingService) {
        Car[] allElectricCars = carBookingService.getAvailableElectricCars();
        printAll("No Electric cars available", allElectricCars);
    }

    private static void viewUsers(UserService userService) {
        printAll("No users.", userService.getUsers());
    }

}


