package com.fullstackproject.stayscape.controller;

import com.fullstackproject.stayscape.dto.HotelDto;
import com.fullstackproject.stayscape.entity.Hotel;
import com.fullstackproject.stayscape.service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotels")
@RequiredArgsConstructor
@Slf4j
public class HotelController {
    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelDto> createHotel(@RequestBody HotelDto hotelDto) {
        log.info("Attempted to create a hotel with name " + hotelDto.getName());
        HotelDto hotel = hotelService.createHotel(hotelDto);
        return new ResponseEntity<>(hotel, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelDto> getHotelByID(@PathVariable Long id) {
        log.info("Attempted to get a hotel with id " + id);
        HotelDto hotel = hotelService.getHotelById(id);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelDto> updateHotelByID(@PathVariable Long id, @RequestBody HotelDto hotelDto) {
        log.info("Attempted to update a hotel with id " + id);
        HotelDto hotel = hotelService.updateHotelById(id, hotelDto);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotelByID(@PathVariable Long id) {
        log.info("Attempted to delete a hotel with id " + id);
        hotelService.deleteHotelById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> ActivateHotelByID(@PathVariable Long id, @RequestBody HotelDto hotelDto) {
        hotelService.activateHotel(id);
        return ResponseEntity.noContent().build();
    }
}
