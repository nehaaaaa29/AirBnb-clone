package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.*;
import com.example.AirBnb_Hotel_Management.entity.Hotel;
import com.example.AirBnb_Hotel_Management.entity.Room;
import com.example.AirBnb_Hotel_Management.entity.User;
import com.example.AirBnb_Hotel_Management.exception.ResourceNotFoundException;
import com.example.AirBnb_Hotel_Management.exception.UnAuthorisedException;
import com.example.AirBnb_Hotel_Management.repository.HotelRepository;
import com.example.AirBnb_Hotel_Management.repository.InventoryRepository;
import com.example.AirBnb_Hotel_Management.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import static com.example.AirBnb_Hotel_Management.util.AppUtils.getCurrentUser;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{

 private final HotelRepository hotelRepository;
private  final ModelMapper modelMapper;
private final InventoryService inventoryService;
private final RoomRepository roomRepository;
    private final InventoryRepository inventoryRepository;
    private final PricingUpdateService pricingUpdateService;
    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("creating a new hotel with name: {}",hotelDto.getName());
       Hotel hotel= modelMapper.map(hotelDto,Hotel.class);
       hotel.setActive(false);

       User user=(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        hotel.setOwner(user);

       hotel =hotelRepository.save(hotel);
       log.info("Created a new hotel with ID: {}",hotelDto.getId());
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("Getting the hotel with ID: {}",id);
       Hotel hotel= hotelRepository
               .findById(id)
               .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id" +id));
        User user=(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (!user.getId().equals(hotel.getOwner().getId())) {
            throw new UnAuthorisedException(
                    "This user does not own this hotel with id: " + hotel
            );
        }

        return modelMapper.map(hotel,HotelDto.class);

    }

    @Override
    public HotelDto updateHotelById(Long id, HotelDto hotelDto) {

        log.info("Updating the hotel with ID: {}",id);
        Hotel hotel= hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id" +id));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!user.getId().equals(hotel.getOwner().getId())) {
            throw new UnAuthorisedException(
                    "This user does not own this hotel with id: " + hotel
            );
        }


        Boolean currentActive = hotel.getActive();

        modelMapper.map(hotelDto, hotel);

        if (hotelDto.getActive() == null) {
            hotel.setActive(currentActive);
        }

        hotel.setId(id);

        hotel = hotelRepository.save(hotel);
       return modelMapper.map(hotel,HotelDto.class);


    }

    @Override
    @Transactional
    public void deleteHotelById(Long id) {
        Hotel hotel= hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id" +id));

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!user.getId().equals(hotel.getOwner().getId())) {
            throw new UnAuthorisedException(
                    "This user does not own this hotel with id: " + id
            );
        }



        for(Room room: hotel.getRooms()){
            inventoryService.deleteAllInventories(room);
            roomRepository.deleteById(room.getId());
        }
        hotelRepository.deleteById(id);

    }


    @Override
    @Transactional
    public void activeHotel(Long hotelId) {

        log.info("Activating hotel with ID: {}", hotelId);

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Hotel not found with id: " + hotelId));

        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        if (!user.getId().equals(hotel.getOwner().getId())) {
            throw new UnAuthorisedException(
                    "This user does not own this hotel with id: " + hotelId);
        }

        // Activate hotel
        hotel.setActive(true);
        hotelRepository.save(hotel);

        // Generate inventory only if it does not already exist
        for (Room room : hotel.getRooms()) {
            inventoryService.initializeRoomForAYear(room);
        }

        // Generate HotelMinPrice records immediately
        pricingUpdateService.updateHotelPrices(hotel);

        log.info("Hotel activated and prices generated successfully for hotel ID: {}",
                hotelId);
    }

    @Override
    public HotelInfoDto getHotelInfoById(Long hotelId, HotelInfoRequestDto hotelInfoRequestDto) {
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with ID: "+hotelId));

        long daysCount = ChronoUnit.DAYS.between(hotelInfoRequestDto.getStartDate(), hotelInfoRequestDto.getEndDate())+1;

        List<RoomPriceDto> roomPriceDtoList = inventoryRepository.findRoomAveragePrice(hotelId,
                hotelInfoRequestDto.getStartDate(), hotelInfoRequestDto.getEndDate(),
                hotelInfoRequestDto.getRoomsCount(), daysCount);

        List<RoomPriceResponseDto> rooms = roomPriceDtoList.stream()
                .map(roomPriceDto -> {
                    RoomPriceResponseDto roomPriceResponseDto = modelMapper.map(roomPriceDto.getRoom(),
                            RoomPriceResponseDto.class);
                    roomPriceResponseDto.setPrice(roomPriceDto.getPrice());
                    return roomPriceResponseDto;
                })
                .collect(Collectors.toList());

        return new HotelInfoDto(modelMapper.map(hotel, HotelDto.class), rooms);
    }

    @Override
    public List<HotelDto> getAllHotels() {
        User user = getCurrentUser();
        log.info("Getting all hotels for the admin user with ID: {}", user.getId());
        List<Hotel> hotels = hotelRepository.findByOwner(user);

        return hotels
                .stream()
                .map((element) -> modelMapper.map(element, HotelDto.class))
                .collect(Collectors.toList());
    }



}
