package com.fullstackproject.stayscape.repository;

import com.fullstackproject.stayscape.entity.Inventory;
import com.fullstackproject.stayscape.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
    public void deleteByDateAfter(LocalDate date, Room room);
}
