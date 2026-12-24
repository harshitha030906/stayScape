package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.HotelDto;
import com.fullstackproject.stayscape.dto.HotelInfoDto;
import com.fullstackproject.stayscape.entity.Hotel;

public interface HotelService {
    HotelDto createHotel(HotelDto hotelDto);
    HotelDto getHotelById(Long id);
    HotelDto updateHotelById(Long id, HotelDto hotelDto);
    void deleteHotelById(Long id);
    void activateHotel(Long id);

    HotelInfoDto getHotelInfoById(Long hotelId);
}
