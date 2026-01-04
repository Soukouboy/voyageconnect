package com.voyageconnect.service.service_unitile;

import com.voyageconnect.dao.FlightDAO;
import com.voyageconnect.model.Flight;

import java.util.List;
import java.util.Optional;

public final class FlightService {

    private FlightDAO flightDao;

    public FlightService() {
        this.flightDao = new FlightDAO();
    }

    public Flight create(Flight flight) {
        return flightDao.create(flight);
    }

    public Optional<Flight> findById(Long id) {
        return flightDao.FindById(id);
    }

    public List<Flight> findAll() {
        return flightDao.findAll();
    }

    public List<Flight> findByAirline(String airline) {
        return flightDao.findByAirline(airline);
    }

    public Flight update(Flight flight) {
        return flightDao.update(flight);
    }

    public boolean delete(Long id) {
        return flightDao.delete(id);
    }
}
