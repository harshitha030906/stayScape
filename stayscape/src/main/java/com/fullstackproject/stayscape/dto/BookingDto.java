package com.fullstackproject.stayscape.dto;

import com.fullstackproject.stayscape.entity.Hotel;
import com.fullstackproject.stayscape.entity.Room;
import com.fullstackproject.stayscape.entity.User;
import com.fullstackproject.stayscape.entity.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Set;

@Data
public class BookingDto {
    private Long id;
    private Hotel hotel;
    private Room room;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private BookingStatus bookingStatus;
    private Integer roomsCount;
    private User user;
    private Set<GuestDto> guests;
}
