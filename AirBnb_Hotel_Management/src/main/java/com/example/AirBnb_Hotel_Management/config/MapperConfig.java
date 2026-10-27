package com.example.AirBnb_Hotel_Management.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
    public ModelMapper modelMapper(){
        return new ModelMapper();

    }
}
