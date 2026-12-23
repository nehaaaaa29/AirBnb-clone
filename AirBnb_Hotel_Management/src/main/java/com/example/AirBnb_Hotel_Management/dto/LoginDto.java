package com.example.AirBnb_Hotel_Management.dto;
import com.example.AirBnb_Hotel_Management.entity.enums.Role;
import lombok.Data;

@Data
public class LoginDto {
    private String email;
    private String password;
    private Role loginAs;
}
