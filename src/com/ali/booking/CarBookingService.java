package com.ali.booking;

import com.ali.car.Car;
import com.ali.car.CarDao;
import com.ali.user.User;
import com.ali.user.UserDao;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class CarBookingService {
    private final CarBookingDao carBookingDao;
    CarDao carDao = new CarDao();
    UserDao userDao = new UserDao();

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
        Car[] allCars = carDao.getCars();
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
        if (carId == null) {
            return false;
        }
        for (int i = 0; i < carBookingDao.getBookings().length; i++) {
            CarBooking booking = carBookingDao.getBookings()[i];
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
    
    public CarBookingService(CarBookingDao carBookingDao) {
        this.carBookingDao = carBookingDao;
    }

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {
        // 1. Look up the user by userID
        //  - if not found, throw an exception or print an error
        User matchingUser = userDao.findUserById(userId);
        if (matchingUser == null) {
            throw new IllegalArgumentException("Sorry. There is no match for that ID");
        }

        // 2. Look up the car by carId
        //  - if not found, throw an exception or print an error
        Car matchingCar = carDao.findCarById(carId);
        if (matchingCar == null) {
            throw new IllegalArgumentException("Sorry. There is no match for that car ID");
        }
        // 3. Validate the dates:
        //  - startDate must not be in the past
        //  - endDate must be after startDate
        //  - if invalid, throw IllegalArgumentException or print an error
        validateDates(startDate, endDate);
        
        // 4. Get all current bookings
        CarBooking[] allCurrentBookings = carBookingDao.getBookings();
        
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
