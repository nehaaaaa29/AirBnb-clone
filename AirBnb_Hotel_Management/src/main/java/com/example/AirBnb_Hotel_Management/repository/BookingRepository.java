package com.example.AirBnb_Hotel_Management.repository;

import com.example.AirBnb_Hotel_Management.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Long> {
}
