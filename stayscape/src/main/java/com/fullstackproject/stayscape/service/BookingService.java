package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.BookingDto;
import com.fullstackproject.stayscape.dto.BookingRequest;
import com.fullstackproject.stayscape.dto.GuestDto;

import java.util.List;

public interface BookingService {
    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guests);
}
