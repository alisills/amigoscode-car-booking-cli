package com.ali.booking;

import com.ali.car.Car;
import com.ali.user.User;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class CarBooking {
    private final UUID id;
    private final User user;
    private final Car car;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final BigDecimal price;
    private final BookingStatus status;
    private final LocalDateTime bookedAt;

    public CarBooking(UUID id, User user, Car car, LocalDate startDate, LocalDate endDate, BigDecimal price, BookingStatus status, LocalDateTime bookedAt) {
        Objects.requireNonNull(id, "Id is required");
        this.id = id;
        Objects.requireNonNull(user, "User is required");
        this.user = user;
        Objects.requireNonNull(car, "Car is required");
        this.car = car;
        Objects.requireNonNull(startDate, "Start date is required");
        this.startDate = startDate;
        Objects.requireNonNull(endDate, "End date is required");
        this.endDate = endDate;
        Objects.requireNonNull(price, "Price is required");
        this.price = price;
        Objects.requireNonNull(status, "Status is required");
        this.status = status;
        Objects.requireNonNull(bookedAt, "Booking timestamp is required");
        this.bookedAt = bookedAt;
    }

    public CarBooking cancel() {
        return new CarBooking(this.id, this.user, this.car, this.startDate, this.endDate, this.price, BookingStatus.CANCELLED, this.bookedAt);
    }
    
    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Car getCar() {
        return car;
    }

    public LocalDate getStartDate() { return startDate; }

    public LocalDate getEndDate() { return endDate; }

    public BigDecimal getPrice() { return price; }

    public BookingStatus getStatus() {
        return status;
    }

    public LocalDateTime getBookedAt() { return bookedAt; }

    @Override
    public String toString() {
        return "CarBooking{" +
                "id=" + id +
                ", user=" + user +
                ", car=" + car +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", price=" + price +
                ", status=" + status +
                ", bookedAt=" + bookedAt +
                '}';
    }
}
