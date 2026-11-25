package com.example.AirBnb_Hotel_Management.dto;
import com.example.AirBnb_Hotel_Management.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProfileUpdateRequestDto {
    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
}
