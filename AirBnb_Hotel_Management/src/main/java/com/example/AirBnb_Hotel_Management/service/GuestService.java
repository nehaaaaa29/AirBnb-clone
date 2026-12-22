package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.GuestDto;

import java.util.List;

public interface GuestService {
     List<GuestDto> getAllGuests();

    void updateGuest(Long guestId, GuestDto guestDto);

    void deleteGuest(Long guestId);

    GuestDto addNewGuest(GuestDto guestDto);
}
