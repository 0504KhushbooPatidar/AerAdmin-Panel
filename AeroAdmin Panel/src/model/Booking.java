package model;

import java.time.LocalDateTime;

public class Booking {
    private int bookingId;
    private int flightId;
    private int passengerId;
    private LocalDateTime bookingTime;
    private int seatCount;

    public Booking() {}

    public Booking(int bookingId, int flightId, int passengerId, LocalDateTime bookingTime, int seatCount) {
        this.bookingId = bookingId;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.bookingTime = bookingTime;
        this.seatCount = seatCount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(int seatCount) {
        this.seatCount = seatCount;
    }

   
    @Override
    public String toString() {
        return String.format(
            "\n Booking Details\n" +
            "────────────────────────────\n" +
            " Booking ID   : %s\n" +
            " Flight ID    : %s\n" +
            " Passenger ID : %s\n" +
            " Time         : %s\n" +
            " Seat(s)      : %d\n" +
            "────────────────────────────",
            bookingId, flightId, passengerId, bookingTime, seatCount
        );
    }

}
