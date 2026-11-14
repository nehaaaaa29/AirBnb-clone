package com.example.AirBnb_Hotel_Management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AirBnbHotelManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(AirBnbHotelManagementApplication.class, args);
	}

}
