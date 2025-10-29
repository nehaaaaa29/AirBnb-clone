package com.example.AirBnb_Hotel_Management.controller;

import com.example.AirBnb_Hotel_Management.dto.RoomDto;
import com.example.AirBnb_Hotel_Management.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotels/{hotelId}/rooms")
@RequiredArgsConstructor
public class RoomAdminController {
    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomDto> createNewRoom(@PathVariable Long hotelId, @RequestBody RoomDto roomDto){

        roomService.createNewRoom()
    }

}
