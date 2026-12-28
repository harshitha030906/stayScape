package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.HotelPriceDto;
import com.fullstackproject.stayscape.dto.HotelSearchRequest;
import com.fullstackproject.stayscape.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {
    void initializeRoomsForAYear(Room room);
    void deleteAllInventories(Room room);

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
