package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.HotelDto;
import com.fullstackproject.stayscape.dto.HotelSearchRequest;
import com.fullstackproject.stayscape.entity.Hotel;
import com.fullstackproject.stayscape.entity.Inventory;
import com.fullstackproject.stayscape.entity.Room;
import com.fullstackproject.stayscape.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public void initializeRoomsForAYear(Room room) {
        log.info("Initializing Rooms for an Year");
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusYears(1);
        String city = room.getHotel().getCity();

        for(; !today.isAfter(endDate); today = today.plusDays(1)) {
            Inventory inventory = Inventory.builder().room(room)
                    .closed(false)
                    .bookedCount(0)
                    .reservedCount(0)
                    .totalCount(room.getTotalCount())
                    .date(today)
                    .surgeFactor(BigDecimal.ONE)
                    .price(room.getBasePrice())
                    .hotel(room.getHotel())
                    .city(city)
                    .build();
            inventoryRepository.save(inventory);
        }
    }

    @Override
    public void deleteAllInventories(Room room) {
        log.info("Deleting All Inventories of the room with roomId {}", room.getId());
        inventoryRepository.deleteByRoom(room);
    }

    @Override
    public Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest) {
        log.info("searching hotels in city {}, from {} to {}", hotelSearchRequest.getCity() ,hotelSearchRequest.getStartDate(),hotelSearchRequest.getEndDate());
        Pageable pageable = PageRequest.of(hotelSearchRequest.getPage(), hotelSearchRequest.getSize());

        long dateCount = ChronoUnit.DAYS.between(hotelSearchRequest.getStartDate(), hotelSearchRequest.getEndDate()) + 1;

        Page<Hotel> hotelPage = inventoryRepository.findHotelsWithAvailableInventory(
                hotelSearchRequest.getCity(),
                hotelSearchRequest.getStartDate(),
                hotelSearchRequest.getEndDate(),
                hotelSearchRequest.getRoomCount(),
                dateCount,
                pageable
                );

        return hotelPage.map(hotel -> modelMapper.map(hotel, HotelDto.class));
    }
}
