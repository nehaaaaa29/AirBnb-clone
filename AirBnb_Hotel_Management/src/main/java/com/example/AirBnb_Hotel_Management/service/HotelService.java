package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.HotelDto;
import com.example.AirBnb_Hotel_Management.entity.Hotel;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void  deleteHotelById(Long id);

    void activeHotel(Long hotelId);
}
