package com.fullstackproject.stayscape.controller;

import com.fullstackproject.stayscape.dto.HotelDto;
import com.fullstackproject.stayscape.dto.HotelInfoDto;
import com.fullstackproject.stayscape.dto.HotelSearchRequest;
import com.fullstackproject.stayscape.service.HotelService;
import com.fullstackproject.stayscape.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest) {
        Page page = inventoryService.searchHotels(hotelSearchRequest);
        return  ResponseEntity.ok(page);
    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelById(@PathVariable("hotelId") Long hotelId) {
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
    }

}
