package dao;

import db.DBConnection;
import model.Passenger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {

    public void addPassenger(Passenger passenger) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO passengers (name, gender, age, contact, email) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, passenger.getName());
        ps.setString(2, passenger.getGender());
        ps.setInt(3, passenger.getAge());
        ps.setString(4, passenger.getContact());
        ps.setString(5, passenger.getEmail());
        ps.executeUpdate();
    }

    public Passenger getPassengerById(int passengerId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM passengers WHERE passenger_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, passengerId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Passenger passenger = new Passenger();
            passenger.setPassengerId(rs.getInt("passenger_id"));
            passenger.setName(rs.getString("name"));
            passenger.setGender(rs.getString("gender"));
            passenger.setAge(rs.getInt("age"));
            passenger.setContact(rs.getString("contact"));
            passenger.setEmail(rs.getString("email"));
            return passenger;
        }

        return null;
    }

    public List<Passenger> getAllPassengers() throws SQLException {
        List<Passenger> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM passengers";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Passenger passenger = new Passenger();
            passenger.setPassengerId(rs.getInt("passenger_id"));
            passenger.setName(rs.getString("name"));
            passenger.setGender(rs.getString("gender"));
            passenger.setAge(rs.getInt("age"));
            passenger.setContact(rs.getString("contact"));
            passenger.setEmail(rs.getString("email"));
            list.add(passenger);
        }

        return list;
    }

    public void updatePassengerContact(int passengerId, String newContact, String newEmail) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "UPDATE passengers SET contact = ?, email = ? WHERE passenger_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, newContact);
        ps.setString(2, newEmail);
        ps.setInt(3, passengerId);
        ps.executeUpdate();
    }

    public void deletePassenger(int passengerId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM passengers WHERE passenger_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, passengerId);
        ps.executeUpdate();
    }
}
