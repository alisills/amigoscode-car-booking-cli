package com.ali.booking;

import com.ali.car.Car;
import com.ali.car.CarService;
import com.ali.user.User;
import com.ali.user.UserService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class CarBookingService {
    private final CarBookingDao carBookingDao;
    private final CarService carService;
    private final UserService userService;

    public CarBookingService(CarBookingDao carBookingDao, CarService carService, UserService userService) {
        this.carBookingDao = carBookingDao;
        this.carService = carService;
        this.userService = userService;
    }

    public CarBooking[] getBookings() {
        return carBookingDao.getBookings();
    }

    public CarBooking[] getBookingsForUser(UUID id) {
        userService.getUserById(id);
        CarBooking[] bookings = carBookingDao.getBookings();
            int matchCount = 0;
            for (int i = 0; i < bookings.length; i++) {
                if (bookings[i].getUser().getId().equals(id)) {
                    matchCount++;
                }
            }
            
            CarBooking[] matchingBookings = new CarBooking[matchCount];
            int resultIndex = 0;
            for (int i = 0; i < bookings.length; i++) {
                if (bookings[i].getUser().getId().equals(id)) {
                    matchingBookings[resultIndex] = bookings[i];
                    resultIndex++;
                }
            }
            return matchingBookings;
    }

    public Car[] getAvailableCars() {
        Car[] allCars = carService.getCars();
        CarBooking[] bookings = getBookings();
        boolean availableByIndex[] = new boolean[allCars.length];
        int availableCount = 0;
        for (int i = 0; i < allCars.length; i++) {
            Car car = allCars[i];
            availableByIndex[i] = isKnownCarAvailable(car, bookings);
            if (availableByIndex[i]) {
                availableCount++;
            }
        }
        
        Car[] availableCars = new Car[availableCount];
        int resultIndex = 0;
        for (int i = 0; i < allCars.length; i++) {
            if (availableByIndex[i]) {
                availableCars[resultIndex] = allCars[i];
                resultIndex++;
            }
        }
        return availableCars;
    }

    public Car[] getAvailableElectricCars() {
        Car[] availableCars = getAvailableCars();
        int electricCount = 0;
        for (Car car : availableCars) {
            if (car.isElectric()) {
                electricCount++;
            }
        }
        
        Car[] electricCars = new Car[electricCount];
        int resultIndex = 0;
        for (Car car : availableCars) {
            if (car.isElectric()) {
               electricCars[resultIndex] = car;
               resultIndex++;
            }
        }
        return electricCars;
    }

    private static void validateDates(LocalDate startDate, LocalDate endDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Pickup date is required");
        }
        if (endDate == null) {
            throw new IllegalArgumentException("Return date is required");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Pickup date " + startDate + " is in the past.");
        }
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("Return date " + endDate + " must be after the pickup date " + startDate);
        }
    }

    private boolean isKnownCarAvailable(Car car, CarBooking[] bookings){
        for (CarBooking booking : bookings) {
            Car bookedCar = booking.getCar();
            if (bookedCar.getId().equals(car.getId()) && booking.getStatus() == BookingStatus.ACTIVE) {
                return false;
            }
        }
        return true;
    }

    public void cancelBooking(UUID id) {
        if (carBookingDao.findBookingById(id) == null) {
            throw new IllegalArgumentException("That booking does not exist " + id); 
        }
        carBookingDao.deleteBooking(id);
    }

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {
        User matchingUser = userService.getUserById(userId);
        Car matchingCar = carService.getCarById(carId);

        validateDates(startDate, endDate);

        if (!isKnownCarAvailable(matchingCar, getBookings())) {
            throw new IllegalStateException("The car is already booked");
        }

        long rentalDays = ChronoUnit.DAYS.between(startDate, endDate);

        BigDecimal calculatedPrice = matchingCar.getRentalPricePerDay().multiply(BigDecimal.valueOf(rentalDays));

        LocalDateTime now = LocalDateTime.now();

        CarBooking carBooking = new CarBooking(UUID.randomUUID(), matchingUser, matchingCar, startDate, endDate, calculatedPrice,
                BookingStatus.ACTIVE, now);

        carBookingDao.saveBooking(carBooking);

        return carBooking;
    }
}
