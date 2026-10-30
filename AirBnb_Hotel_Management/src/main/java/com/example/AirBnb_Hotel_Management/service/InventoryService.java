package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.entity.Room;

public interface InventoryService {
    void initializeRoomForAYear(Room room);

    void deleteFutureInventories(Room room);
}
