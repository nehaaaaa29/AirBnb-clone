package com.example.AirBnb_Hotel_Management.dto;

import com.example.AirBnb_Hotel_Management.entity.Hotel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelPriceDto
{
    private Hotel hotel;
    private Double price;
}
