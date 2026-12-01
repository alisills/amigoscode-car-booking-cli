package com.ali.booking;

import com.ali.car.Car;
import com.ali.car.CarService;
import com.ali.user.User;
import com.ali.user.UserService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class CarBookingService {
    private final CarBookingDao carBookingDao;
    private final CarService carService;
    private final UserService userService;
    
    public CarBookingService() {
        carBookingDao = new CarBookingDao();
        carService = new CarService();
        userService = new UserService();
    }

    public CarBooking[] getBookings() {
        return carBookingDao.getBookings();
    }
    
    public CarBooking[] getBookingsForUser(UUID id) {
        CarBooking[] allBookings = getBookings();
        CarBooking[] matchingBookings = new CarBooking[allBookings.length];
        int matchCount = 0;
        for (CarBooking carBooking : allBookings) {
            if (carBooking == null) {
                continue;
            }
            if (carBooking.getUser().getId().equals(id)) {
                matchingBookings[matchCount] = carBooking;
                matchCount++;
            }
        }
        return Arrays.copyOf(matchingBookings, matchCount); 
    }

    public Car[] getAvailableCars() {
        Car[] allCars = carService.getCars();
        Car[] availableCars = new Car[allCars.length];
        int availableCount = 0;
        for (Car car : allCars) {
            if(car == null) {
                continue;
            }
            if (isCarAvailable(car.getId())) {
                availableCars[availableCount] = car;
                availableCount++;
            }
        }
        return Arrays.copyOf(availableCars, availableCount);
    }
    
    public Car[] getAvailableElectricCars() {
        Car[] allElectricCars = getAvailableCars();
        Car[] electricCars = new Car[allElectricCars.length];
        int electricCount = 0;
        for (Car car : allElectricCars) {
            if (car.isElectric()) {
                electricCars[electricCount] = car;
                electricCount++;  
            }
            
        }
        return Arrays.copyOf(electricCars, electricCount);
    }
    
    private static void validateDates(LocalDate startDate, LocalDate endDate) {
        Objects.requireNonNull(startDate, "Pick up date");
        Objects.requireNonNull(endDate, "Return date");
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(startDate + " Should not be in the past");
        }
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException(startDate + " " + endDate + " return date must be after the pickup date");
        }
    }
    
    public boolean isCarAvailable(UUID carId) {
        carService.getCarById(carId);
        for (CarBooking booking : carBookingDao.getBookings()) {
            if (booking == null) {
                continue;
            }
            Car car = booking.getCar();
            
            if (carId.equals(car.getId()) && booking.getStatus() == BookingStatus.ACTIVE) {
                return false;
            }
        }
        return true;
    }
    
    public void deleteBooking(UUID id) {
        boolean bookingDelete = carBookingDao.deleteBooking(id);
        if (!bookingDelete) {
            throw new IllegalArgumentException("That booking does not exist " + id);
        }
    }

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {
        // 1. Look up the user by userID
        //  - if not found, throw an exception or print an error
        User matchingUser = userService.getUserById(userId);

        // 2. Look up the car by carId
        //  - if not found, throw an exception or print an error
        Car matchingCar = carService.getCarById(carId);
        // 3. Validate the dates:
        //  - startDate must not be in the past
        //  - endDate must be after startDate
        //  - if invalid, throw IllegalArgumentException or print an error
        validateDates(startDate, endDate);
        
        // 4. Get all current bookings
        
        // 5. Check whether an active booking already holds this car
        //  - if it does, reject: the car is not available
        if (!isCarAvailable(carId)) {
            throw new IllegalStateException("The car is already booked");
        }
        // 6. Count the days with ChronoUnit.DAYS.between(startDate, endDate)
        long rentalDays = ChronoUnit.DAYS.between(startDate, endDate);
        // 7. Calculate the price: car.getRentalPricePerDay() x numberOfDays
        BigDecimal calculatedPrice = matchingCar.getRentalPricePerDay().multiply(BigDecimal.valueOf(rentalDays));
        // 8. Build a carBooking with a UUID, user, car, dates, price,
        LocalDateTime now = LocalDateTime.now();
        CarBooking carBooking = new CarBooking(UUID.randomUUID(),matchingUser, matchingCar,startDate,endDate,calculatedPrice, 
                BookingStatus.ACTIVE, now);
        // 9. Save the booking through the DAO
        carBookingDao.saveBooking(carBooking);
        // 10. Return the saved

        return carBooking;
    }
}
