package com.example.AirBnb_Hotel_Management.dto;

import com.example.AirBnb_Hotel_Management.entity.User;
import com.example.AirBnb_Hotel_Management.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {


        private Long id;
        private User user;
        private String name;
        private Gender gender;
        private Integer age;


}
