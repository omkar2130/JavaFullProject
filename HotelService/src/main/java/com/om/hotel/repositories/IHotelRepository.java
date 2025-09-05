package com.om.hotel.repositories;

import com.om.hotel.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IHotelRepository extends JpaRepository<Hotel,String> {
}
