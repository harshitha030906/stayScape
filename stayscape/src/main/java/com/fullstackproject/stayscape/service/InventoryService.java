package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.entity.Room;

import java.time.LocalDate;

public interface InventoryService {
    void initializeRoomsForAYear(Room room);
    void deleteFutureInventories(Room room);
}
