package com.fullstackproject.stayscape.dto;

import com.fullstackproject.stayscape.entity.HotelContactInfo;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class HotelDto {

    private Long id;
    private String city;
    private boolean active;
    private List<String> photos = new ArrayList<>();
    private List<String> amenities = new ArrayList<>();
    private HotelContactInfo contactInfo;
    private String name;
}
