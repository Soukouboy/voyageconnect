package com.voyageconnect.service.service_unitile;

import com.voyageconnect.dao.HotelDAO;
import com.voyageconnect.model.Hotel;

import java.util.List;
import java.util.Optional;

public class HotelService {

    private HotelDAO hotelDao;

    public HotelService() {
        this.hotelDao = new HotelDAO();
    }

    public Hotel create(Hotel hotel) {
        return hotelDao.create(hotel);
    }

    public Optional<Hotel> findById(Long id) {
        return hotelDao.FindById(id);
    }

    public List<Hotel> findAll() {
        return hotelDao.findAll();
    }

    public Hotel update(Hotel hotel) {
        return hotelDao.update(hotel);
    }

    public boolean delete(Long id) {
        return hotelDao.delete(id);
    }
}
