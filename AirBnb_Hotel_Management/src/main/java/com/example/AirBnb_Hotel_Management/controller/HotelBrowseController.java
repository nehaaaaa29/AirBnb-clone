package com.example.AirBnb_Hotel_Management.controller;

import com.example.AirBnb_Hotel_Management.dto.HotelDto;
import com.example.AirBnb_Hotel_Management.dto.HotelInfoDto;
import com.example.AirBnb_Hotel_Management.dto.HotelPriceDto;
import com.example.AirBnb_Hotel_Management.dto.HotelSearchRequest;
import com.example.AirBnb_Hotel_Management.service.HotelService;
import com.example.AirBnb_Hotel_Management.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelPriceDto>>searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest){

      var page=inventoryService.searchHotels(hotelSearchRequest);
        return ResponseEntity.ok(page);

    }

   @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable Long hotelId) {
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
   }


}
