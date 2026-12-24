package com.fullstackproject.stayscape.dto;

import com.fullstackproject.stayscape.entity.User;
import com.fullstackproject.stayscape.entity.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;

@Data
public class GuestDto {
    private Long id;
    private User user;
    private Integer age;
    private String name;
    private Gender gender;
}
