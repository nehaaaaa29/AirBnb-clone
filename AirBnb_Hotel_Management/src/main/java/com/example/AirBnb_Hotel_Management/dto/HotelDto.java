package com.example.AirBnb_Hotel_Management.dto;

import com.example.AirBnb_Hotel_Management.entity.HotelContactInfo;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

public class HotelDto {

    private  Long id;


    private String name;

    private String city;


    private String[] photos;


    private  String[] amenities;



    private HotelContactInfo contactInfo;

    private Boolean active;


}
