package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.HotelDto;
import com.example.AirBnb_Hotel_Management.entity.Hotel;

public interface HotelService {

    Hotel createNewHotel(HotelDto hotelDto);

}
