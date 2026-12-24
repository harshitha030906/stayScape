package com.fullstackproject.stayscape.service;

import com.fullstackproject.stayscape.dto.BookingDto;
import com.fullstackproject.stayscape.dto.BookingRequest;

public interface BookingService {
    BookingDto initialiseBooking(BookingRequest bookingRequest);
}
