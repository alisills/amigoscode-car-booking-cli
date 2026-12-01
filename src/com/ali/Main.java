package com.ali;

import com.ali.booking.CarBooking;
import com.ali.booking.CarBookingService;
import com.ali.car.Car;
import com.ali.car.CarService;
import com.ali.user.User;
import com.ali.user.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;

public class Main {
    // Entry point
    static void main(String[] args) {
        // Dependencies
        CarService carService = new CarService();
        UserService userService = new UserService();
        CarBookingService carBookingService = new CarBookingService();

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
                        viewUserBookings(userService, carBookingService);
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
                IO.print(e.getMessage());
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
        String line2 = ask(prompt);
        try {
            return LocalDate.parse(line2);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Enter the date in YYYY-MM-DD format.");
        }
    }
    
    private static UUID askUUID(String prompt) {
        String line = ask(prompt);
        try {
            return UUID.fromString(line);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Please enter a valid UUID");
        }
    }

    // Menu actions
    private static void bookCar(UserService userService, CarService carService, CarBookingService carBookingService) {
        UUID parsedInputIdText = askUUID("What is your UUID?: ");
        userService.getUserById(parsedInputIdText);
        
        UUID parsedInputCarText = askUUID("What car's UUID?: ");
        carService.getCarById(parsedInputCarText);
        LocalDate parsedPickupDate = askDate("When would you like to pick the car up? " +
                "Input the date as YYYY-MM-DD. ex: 2026-12-01: ");
        LocalDate parsedReturnDate = askDate("When do you plan on returning the car? ");
        CarBooking bookingConfirm = carBookingService.bookCar(parsedInputIdText, parsedInputCarText, parsedPickupDate, parsedReturnDate);
        IO.println("Your confirmation is as follows: " + bookingConfirm);
        IO.println("Your booking ID: " + bookingConfirm.getId());
    }

    private static void deleteBooking(CarBookingService carBookingService) {
        UUID parsedDeleteBooking = askUUID("What is the UUID for the booking that you would like to delete? ");
        carBookingService.deleteBooking(parsedDeleteBooking);
        IO.println("Booking deleted");
    }

    private static void viewUserBookings(UserService userService, CarBookingService carBookingService) {
        UUID parsedUserInputIdText = askUUID("What is your UUID?: ");
        userService.getUserById(parsedUserInputIdText);
        CarBooking[] userBookings = carBookingService.getBookingsForUser(parsedUserInputIdText);
        for (CarBooking carBooking : userBookings) {
            if (carBooking == null) {
                continue;
            }
            IO.println(carBooking.getCar());
        }
        if (userBookings.length == 0) {
            IO.println("This user has no bookings.");
        }
    }

    private static void viewAllBookings(CarBookingService carBookingService) {
        CarBooking[] allBookings = carBookingService.getBookings();
        if (allBookings.length == 0) {
            IO.println("No bookings.");
        }
        for (CarBooking carBooking : allBookings) {
            IO.println(carBooking);
        }
    }

    private static void viewAvailableCars(CarBookingService carBookingService) {
        Car[] allCars = carBookingService.getAvailableCars();
        if (allCars.length == 0) {
            IO.println("No cars available");
        }
        for (Car car : allCars) {
            IO.println(car);
        }
    }

    private static void viewAvailableElectricCars(CarBookingService carBookingService) {
        Car[] allElectricCars = carBookingService.getAvailableElectricCars();
        if (allElectricCars.length == 0) {
            IO.println("No Electric cars available");
        }
        for (Car car : allElectricCars) {
            IO.println(car);
        }
    }

    private static void viewUsers(UserService userService) {
        for (User users : userService.getUsers()) {
            IO.println(users);
        }
    }

}


