package com.voyageconnect.service;

import com.voyageconnect.dao.DestinationDAO;
import com.voyageconnect.model.Destination;

import java.util.List;
import java.util.Optional;

public class DestinationService {

    private DestinationDAO destinationDao;

    public DestinationService() {
        this.destinationDao = new DestinationDAO();
    }

    public Destination create(Destination d) {
        return destinationDao.create(d);
    }

    public Optional<Destination> findById(Long id) {
        return destinationDao.FindById(id);
    }

    public List<Destination> findAll() {
        return destinationDao.findAll();
    }

    public Destination update(Destination d) {
        return destinationDao.update(d);
    }

    public boolean delete(Long id) {
        return destinationDao.delete(id);
    }
}
