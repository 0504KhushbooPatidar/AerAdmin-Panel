package dao;

import db.DBConnection;

import model.Flight;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    public void addFlight(Flight flight) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO flights (flight_name, source, destination, departure_time,"
        		+ " arrival_time, total_seats, available_seats) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, flight.getFlightName());
        ps.setString(2, flight.getSource());
        ps.setString(3, flight.getDestination());
        ps.setString(4, flight.getDepartureTime());
        ps.setString(5, flight.getArrivalTime());
        ps.setInt(6, flight.getTotalSeats());
        ps.setInt(7, flight.getAvailableSeats());
        ps.executeUpdate();
    }

    public List<Flight> getAllFlights() throws SQLException {
        List<Flight> flights = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM flights";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Flight flight = new Flight();
            flight.setFlightId(rs.getInt("flight_id"));
            flight.setFlightName(rs.getString("flight_name"));
            flight.setSource(rs.getString("source"));
            flight.setDestination(rs.getString("destination"));
            flight.setDepartureTime(rs.getString("departure_time"));
            flight.setArrivalTime(rs.getString("arrival_time"));
            flight.setTotalSeats(rs.getInt("total_seats"));
            flight.setAvailableSeats(rs.getInt("available_seats"));
            flights.add(flight);
        }

        return flights;
    }

    public void updateAvailableSeats(int flightId, int newAvailableSeats) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "UPDATE flights SET available_seats = ? WHERE flight_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, newAvailableSeats);
        ps.setInt(2, flightId);
        ps.executeUpdate();
    }

    public void deleteFlight(int flightId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM flights WHERE flight_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, flightId);
        ps.executeUpdate();
    }

    public Flight getFlightById(int flightId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM flights WHERE flight_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, flightId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Flight flight = new Flight();
            flight.setFlightId(rs.getInt("flight_id"));
            flight.setFlightName(rs.getString("flight_name"));
            flight.setSource(rs.getString("source"));
            flight.setDestination(rs.getString("destination"));
            flight.setDepartureTime(rs.getString("departure_time"));
            flight.setArrivalTime(rs.getString("arrival_time"));
            flight.setTotalSeats(rs.getInt("total_seats"));
            flight.setAvailableSeats(rs.getInt("available_seats"));
            return flight;
        }

        return null;
    }
}

