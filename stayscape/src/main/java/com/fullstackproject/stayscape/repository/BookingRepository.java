package com.fullstackproject.stayscape.repository;

import com.fullstackproject.stayscape.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
