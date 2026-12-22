package com.example.AirBnb_Hotel_Management.dto;
import com.example.AirBnb_Hotel_Management.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UserDto {
    private Long id;
    private String email;
    private String name;
    private Gender gender;
    private LocalDate dateOfBirth;
}
