package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.RoomDto;

import java.util.List;

public interface RoomService {
    RoomDto createNewRoom(RoomDto roomDto);
    List<RoomDto> getAllRoomsInHotel(Long hotelId);

}
