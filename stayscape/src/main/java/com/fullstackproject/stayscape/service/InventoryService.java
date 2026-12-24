package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.HotelDto;
import com.fullstackproject.stayscape.dto.HotelSearchRequest;
import com.fullstackproject.stayscape.entity.Room;
import org.springframework.data.domain.Page;

import java.time.LocalDate;

public interface InventoryService {
    void initializeRoomsForAYear(Room room);
    void deleteAllInventories(Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
