/*
TODO: 
1. All 8 menu options work
2. Booking a care that's already booked is rejected
3. Deleting a booking makes the care available again
4. The price equals the daily rate times the number of days
5. The menu keeps looping until you pick Exit
 */

/* ! When booking a car, check whether the car is already booked. If it is, reject the booking and tell the user.
        A car becomes available again only when its booking is deleted.
 */

/* # DEFINITION OF DONE
* All eight menu options work end to end
* Booking an already booked car is rejected with a clear message
* Deleting a booking makes the car available again
* Price equals rental price per day multiplied by the number of days
* The CLI loops until option 8 is selected
* */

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
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        // Dependencies
        CarDao carDao = new CarDao();
        CarService carService = new CarService(carDao);
        UserDao userDao = new UserDao();
        UserService userService = new UserService();
        CarBookingDao carBookingDao = new CarBookingDao(1);
        CarBookingService carBookingService = new CarBookingService(carBookingDao);
        
        // Workflow through CarService
        String fetchBrands = carDao.getBrand();
        
        try {
            Scanner scanner = new Scanner(System.in);
            IO.println("What brand of car would you like? " + fetchBrands);
            String inputBrand = scanner.nextLine();
            IO.println(inputBrand);

            scanner.close();
        } catch (Exception e) {
            IO.println("That car was not found " + e.getMessage());
        }

        // 1 - Book Car
        // 2 - Delete Booking
        // 3 - View All User Booked Cars
        // 4 - View All Bookings
        // 5 - View Available Cars
        for (Car car : carDao.getLot()) {
            IO.println(car);
        }
        // 6 - View Available Electric Cars
        for (Car car : carDao.getLot()) {
            IO.println(car.isElectric());
        }
        // 7 - View All Users
        for (User users : userDao.getUsers())
        IO.println(users);
        // 8 - Exit
        
    }
}

