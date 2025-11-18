package service;

import dao.FlightDAO;
import model.Flight;

import java.sql.SQLException;
import java.util.List;

public class FlightService {

    private FlightDAO flightDAO;

    public FlightService() {
        flightDAO = new FlightDAO();
    }

    public void addFlight(Flight flight) throws SQLException {
        flightDAO.addFlight(flight);
    }

    public List<Flight> getAllFlights() throws SQLException {
        return flightDAO.getAllFlights();
    }

    public Flight getFlightById(int flightId) throws SQLException {
        return flightDAO.getFlightById(flightId);
    }

    public void updateAvailableSeats(int flightId, int newSeats) throws SQLException {
        flightDAO.updateAvailableSeats(flightId, newSeats);
    }

    public void deleteFlight(int flightId) throws SQLException {
        flightDAO.deleteFlight(flightId);
    }
}
