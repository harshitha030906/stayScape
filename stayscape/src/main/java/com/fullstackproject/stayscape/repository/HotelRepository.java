package com.fullstackproject.stayscape.repository;

import com.fullstackproject.stayscape.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
