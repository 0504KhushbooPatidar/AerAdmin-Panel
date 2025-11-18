package dao;

import db.DBConnection;

import model.Booking;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public void addBooking(Booking booking) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO bookings (flight_id, passenger_id, booking_time, seat_count) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, booking.getFlightId());
        ps.setInt(2, booking.getPassengerId());
        ps.setTimestamp(3, Timestamp.valueOf(booking.getBookingTime()));
        ps.setInt(4, booking.getSeatCount());
        ps.executeUpdate();
    }

    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM bookings";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Booking booking = new Booking();
            booking.setBookingId(rs.getInt("booking_id"));
            booking.setFlightId(rs.getInt("flight_id"));
            booking.setPassengerId(rs.getInt("passenger_id"));
            booking.setBookingTime(rs.getTimestamp("booking_time").toLocalDateTime());
            booking.setSeatCount(rs.getInt("seat_count"));
            list.add(booking);
        }

        return list;
    }

    public Booking getBookingById(int bookingId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM bookings WHERE booking_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, bookingId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Booking booking = new Booking();
            booking.setBookingId(rs.getInt("booking_id"));
            booking.setFlightId(rs.getInt("flight_id"));
            booking.setPassengerId(rs.getInt("passenger_id"));
            booking.setBookingTime(rs.getTimestamp("booking_time").toLocalDateTime());
            booking.setSeatCount(rs.getInt("seat_count"));
            return booking;
        }

        return null;
    }

    public void deleteBooking(int bookingId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM bookings WHERE booking_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, bookingId);
        ps.executeUpdate();
    }
}
