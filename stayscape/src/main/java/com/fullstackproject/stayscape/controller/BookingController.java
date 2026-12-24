package com.fullstackproject.stayscape.controller;

import com.fullstackproject.stayscape.dto.BookingDto;
import com.fullstackproject.stayscape.dto.BookingRequest;
import com.fullstackproject.stayscape.dto.GuestDto;
import com.fullstackproject.stayscape.service.BookingService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/init")
    public ResponseEntity<BookingDto> initiateBooking(@RequestBody BookingRequest bookingRequest) {
        return ResponseEntity.ok(bookingService.initialiseBooking(bookingRequest));
    }


    @PostMapping("/{bookingId}/addGuests")
    public ResponseEntity<BookingDto> addGuests(@PathVariable Long bookingId, @RequestBody List<GuestDto> guests){
        return ResponseEntity.ok(bookingService.addGuests(bookingId, guests));
    }
}
