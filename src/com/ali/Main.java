package com.ali;

import com.ali.booking.CarBooking;
import com.ali.booking.CarBookingDao;
import com.ali.booking.CarBookingService;
import com.ali.car.Car;
import com.ali.car.CarDao;
import com.ali.car.CarService;
import com.ali.user.User;
import com.ali.user.UserDao;
import com.ali.user.UserService;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;

public class Main {
    static void main(String[] args) {
        // Dependencies
        CarDao carDao = new CarDao();
        CarService carService = new CarService(carDao);
        UserDao userDao = new UserDao();
        UserService userService = new UserService(userDao);
        CarBookingDao carBookingDao = new CarBookingDao(carDao.getCars().length);
        CarBookingService carBookingService = new CarBookingService(carBookingDao);
        
        
            int choice = 0;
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
                
                try {
                    var input = IO.readln("Enter a choice (1-8): ");
                    choice = Integer.parseInt(input);
                    if (choice < 1 || choice > 8) {
                        IO.println("Invalid choice please input a number between 1-8.");
                        continue;
                    } 
                    if (choice == 8) {
                        break;
                    }
                } catch (NumberFormatException e) {
                    IO.println("Invalid input. Please choose a number.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        try {
                            String inputIdText = IO.readln("What is your UUID?: ");
                            UUID parsedInputIdText = UUID.fromString(inputIdText);
                            userService.getUserById(parsedInputIdText);
                            String inputCarText = IO.readln("What car's UUID?: ");
                            UUID parsedInputCarText = UUID.fromString(inputCarText);
                            carService.getCarById(parsedInputCarText);
                            String pickupDate = IO.readln("When would you like to pick the car up? " +
                                    "Input the date as YYYY-MM-DD. ex: 2026-12-01: ");
                            LocalDate parsedPickupDate = LocalDate.parse(pickupDate);
                            String returnDate = IO.readln("When do you plan on returning the car? ");
                            LocalDate parsedReturnDate = LocalDate.parse(returnDate);
                            CarBooking bookingConfirm = carBookingService.bookCar(parsedInputIdText, parsedInputCarText, parsedPickupDate, parsedReturnDate);
                            IO.println("Your confirmation is as follows: " + bookingConfirm);
                            IO.println("Your booking ID: " + bookingConfirm.getId());
                        } catch (IllegalArgumentException | DateTimeParseException | IllegalStateException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case 2:
                        try {
                            String deleteBookingInput = IO.readln("What is the UUID for the booking that you would like to delete? ");
                            UUID parsedDeleteBooking = UUID.fromString(deleteBookingInput);
                            boolean bookingDeleted = carBookingDao.deleteBooking(parsedDeleteBooking);
                            if (bookingDeleted) {
                                IO.println("Booking deleted");
                            } else {
                                IO.println("That ID doesn't match a current booking");
                            }
                        } catch (IllegalArgumentException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case 3:
                        try {
                            String inputUserIdText = IO.readln("What is your UUID?: ");
                            UUID parsedUserInputIdText = UUID.fromString(inputUserIdText);
                            for (CarBooking carBooking : carBookingDao.getCarBookings()) {
                                if (carBooking == null) {
                                    continue;
                                }
                                var owner = carBooking.getUser();
                                var ownersId = owner.getId();
                                if (ownersId.equals(parsedUserInputIdText)) {
                                    IO.println(carBooking.getCar());
                                    IO.println(carBooking.getUser());
                                }
                                
                            }
                        } catch (IllegalArgumentException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case 4:
                        for (CarBooking carBooking : carBookingDao.getCarBookings()) {
                            if (carBooking == null) {
                                continue;
                            }
                            IO.println(carBooking);
                        }
                        break;
                    case 5:
                        for (Car car : carService.getCars()) {
                            if (car == null) {
                                continue;
                            }
                            if (carBookingService.isCarAvailable(car.getId())) {
                                IO.println(car);  
                            }
                        }
                        break;
                    case 6:
                        for (Car car : carService.getCars()) {
                            if (car == null) {
                                continue;
                            }
                            if(car.isElectric() && carBookingService.isCarAvailable(car.getId())) {
                                IO.println(car); 
                            }
                            
                        }
                        break;
                    case 7:
                        for (User users : userService.getUsers()) {
                            IO.println(users);
                        }
                        break;
                    default:
                        IO.println("You selected option " + choice + "\n");
                }
                
            }
            
        }
    }


