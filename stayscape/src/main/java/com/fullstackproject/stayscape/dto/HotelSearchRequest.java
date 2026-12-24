package com.fullstackproject.stayscape.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.engine.jdbc.Size;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Data
@Getter
@Setter
public class HotelSearchRequest {
    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer roomCount;

    private Integer page=0;
    private Integer size=10;
}
