package com.fullstackproject.stayscape.dto;

import com.fullstackproject.stayscape.entity.Hotel;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class RoomDto {
    private Long id;
    private List<String> photos = new ArrayList<>();
    private List<String> amenities = new ArrayList<>();
    private Integer totalCount;
    private Integer capacity;
    private String type;
    private BigDecimal basePrice;
}
