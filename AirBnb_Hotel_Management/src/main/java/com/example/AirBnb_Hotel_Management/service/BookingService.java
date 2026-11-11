package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.BookingDto;
import com.example.AirBnb_Hotel_Management.dto.BookingRequest;
import com.example.AirBnb_Hotel_Management.dto.GuestDto;

import java.util.List;

public interface BookingService {
    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);
}
