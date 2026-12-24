package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}