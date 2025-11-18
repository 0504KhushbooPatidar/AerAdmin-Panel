package service;

import dao.BookingDAO;
import dao.FlightDAO;
import dao.PassengerDAO;
import model.Booking;
import model.Flight;
import model.Passenger;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class BookingService {

    private BookingDAO bookingDAO;
    private FlightDAO flightDAO;
    private PassengerDAO passengerDAO;

    public BookingService() {
        bookingDAO = new BookingDAO();
        flightDAO = new FlightDAO();
        passengerDAO = new PassengerDAO();
    }

    public void bookFlight(int flightId, int passengerId, int seatCount) throws SQLException {
        Flight flight = flightDAO.getFlightById(flightId);

        if (flight == null) {
            throw new SQLException("Flight not found.");
        }

        if (seatCount <= 0 || seatCount > flight.getAvailableSeats()) {
            throw new SQLException("Not enough available seats.");
        }

        Passenger passenger = passengerDAO.getPassengerById(passengerId);
        if (passenger == null) {
            throw new SQLException("Passenger not found.");
        }

        Booking booking = new Booking();
        booking.setFlightId(flightId);
        booking.setPassengerId(passengerId);
        booking.setBookingTime(LocalDateTime.now());
        booking.setSeatCount(seatCount);

        bookingDAO.addBooking(booking);

        int updatedSeats = flight.getAvailableSeats() - seatCount;
        flightDAO.updateAvailableSeats(flightId, updatedSeats);
    }

    public List<Booking> getAllBookings() throws SQLException {
        return bookingDAO.getAllBookings();
    }

    public Booking getBookingById(int bookingId) throws SQLException {
        return bookingDAO.getBookingById(bookingId);
    }

    public void cancelBooking(int bookingId) throws SQLException {
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            throw new SQLException("Booking not found.");
        }

        Flight flight = flightDAO.getFlightById(booking.getFlightId());
        if (flight != null) {
            int updatedSeats = flight.getAvailableSeats() + booking.getSeatCount();
            flightDAO.updateAvailableSeats(flight.getFlightId(), updatedSeats);
        }

        bookingDAO.deleteBooking(bookingId);
    }
}
