package com.example.AirBnb_Hotel_Management.repository;

import com.example.AirBnb_Hotel_Management.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
}
