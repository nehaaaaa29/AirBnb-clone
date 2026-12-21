package com.example.AirBnb_Hotel_Management.controller;

import com.example.AirBnb_Hotel_Management.dto.HotelDto;
import com.example.AirBnb_Hotel_Management.service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/hotels")
@RequiredArgsConstructor
@Slf4j
public class HotelController {
    private  final HotelService hotelService;

 @PostMapping
    public ResponseEntity<HotelDto> createNewHotel(@RequestBody HotelDto hotelDto){
    log.info("Attempting to create a new hotel with name:"+hotelDto.getName());
    HotelDto hotel=hotelService.createNewHotel(hotelDto);
    return new ResponseEntity<>(hotel, HttpStatus.CREATED);
}

@GetMapping("/{hotelId}")
    public ResponseEntity<HotelDto>getHotelById(@PathVariable Long hotelId){
    HotelDto  hotelDto =hotelService.getHotelById(hotelId);
    return ResponseEntity.ok(hotelDto);
}

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDto>updateHotelById(@PathVariable Long hotelId,@RequestBody HotelDto hotelDto){
        HotelDto  hotel =hotelService.updateHotelById(hotelId, hotelDto);
        return ResponseEntity.ok(hotel);
    }


    @DeleteMapping("/{hotelId}")
    public  ResponseEntity<Void>DeleteHotelById(@PathVariable Long hotelId){
    hotelService.deleteHotelById(hotelId);
    return  ResponseEntity.noContent().build();
    }

    @PatchMapping("/{hotelId}")
    public  ResponseEntity<Void>activateHotelById(@PathVariable Long hotelId){
        hotelService.activeHotel(hotelId);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<HotelDto>> getAllHotels(){
     return ResponseEntity.ok(hotelService.getAllHotels());
    }

}
