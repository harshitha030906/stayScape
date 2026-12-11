package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.RoomDto;
import com.fullstackproject.stayscape.entity.Hotel;
import com.fullstackproject.stayscape.entity.Room;
import com.fullstackproject.stayscape.exception.ResourceNotFoundException;
import com.fullstackproject.stayscape.repository.HotelRepository;
import com.fullstackproject.stayscape.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;

    @Override
    public RoomDto createRoom(Long hotelId, RoomDto roomDto) {
        log.info("Creating room in the  hotel with Id" + hotelId);
        Hotel hotel =  hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id " + hotelId));
        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);
        room = roomRepository.save(room);

        //create inventory as soon as room is created
        if(hotel.isActive()){
            inventoryService.initializeRoomsForAYear(room);
        }

        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRooms(Long hotelId) {
        log.info("Getting rooms in the  hotel with Id" + hotelId);
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id " + hotelId));
        List<RoomDto> rooms = hotel.getRooms()
                .stream().map((element) -> modelMapper.map(element, RoomDto.class)).toList();
        return rooms;
    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        log.info("Getting room with Id" + roomId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id " + roomId));
        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    @Transactional
    public void deleteRoomById(Long id) {
        log.info("Deleting room with Id" + id);
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id " + id));
        //delete all future inventory for this room
        inventoryService.deleteFutureInventories(room);

        roomRepository.deleteById(id);
    }
}
