package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.HotelDto;
import com.example.AirBnb_Hotel_Management.dto.HotelInfoDto;
import com.example.AirBnb_Hotel_Management.dto.HotelInfoRequestDto;
import com.example.AirBnb_Hotel_Management.entity.Hotel;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void  deleteHotelById(Long id);

    void activeHotel(Long hotelId);


     HotelInfoDto getHotelInfoById(Long hotelId , HotelInfoRequestDto hotelInfoRequestDto);

     List<HotelDto> getAllHotels();
}
