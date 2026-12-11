package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.RoomDto;

import java.util.List;

public interface RoomService {
    RoomDto createRoom(Long hotelId, RoomDto roomDto);
    List<RoomDto> getAllRooms(Long hotelId);
    RoomDto getRoomById(Long id);
    void deleteRoomById(Long id);
}
