package com.voyageconnect.service.service_unitile;

import com.voyageconnect.dao.CIRCUITDAO;
import com.voyageconnect.model.Circuit;

import java.util.List;
import java.util.Optional;

public class CircuitService {

    private CIRCUITDAO circuitDao;

    public CircuitService() {
        this.circuitDao = new CIRCUITDAO();
    }

    public Circuit create(Circuit circuit) {
        return circuitDao.create(circuit);
    }

    public Optional<Circuit> findById(Long id) {
        return circuitDao.FindById(id);
    }

    public List<Circuit> findAll() {
        return circuitDao.findAll();
    }

    public Circuit update(Circuit circuit) {
        return circuitDao.update(circuit);
    }

    public boolean delete(Long id) {
        return circuitDao.delete(id);
    }
}
