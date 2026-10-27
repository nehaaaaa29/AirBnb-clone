package com.example.AirBnb_Hotel_Management.repository;

import com.example.AirBnb_Hotel_Management.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room,Long> {
}
