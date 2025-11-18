package service;

import dao.PassengerDAO;
import model.Passenger;

import java.sql.SQLException;
import java.util.List;

public class PassengerService {

    private PassengerDAO passengerDAO;

    public PassengerService() {
        passengerDAO = new PassengerDAO();
    }

    public void addPassenger(Passenger passenger) throws SQLException {
        passengerDAO.addPassenger(passenger);
    }

    public Passenger getPassengerById(int passengerId) throws SQLException {
        return passengerDAO.getPassengerById(passengerId);
    }

    public List<Passenger> getAllPassengers() throws SQLException {
        return passengerDAO.getAllPassengers();
    }

    public void updatePassengerContact(int passengerId, String newContact, String newEmail) throws SQLException {
        passengerDAO.updatePassengerContact(passengerId, newContact, newEmail);
    }

    public void deletePassenger(int passengerId) throws SQLException {
        passengerDAO.deletePassenger(passengerId);
    }
}
