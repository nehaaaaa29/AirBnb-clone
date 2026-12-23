package com.example.AirBnb_Hotel_Management.repository;

import com.example.AirBnb_Hotel_Management.entity.Guest;
import com.example.AirBnb_Hotel_Management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByUser(User user);

}
