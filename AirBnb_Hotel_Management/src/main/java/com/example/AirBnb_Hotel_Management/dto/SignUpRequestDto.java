package com.example.AirBnb_Hotel_Management.dto;
import lombok.Data;

@Data
public class SignUpRequestDto {
    private String email;
    private String password;
    private String name;
}
