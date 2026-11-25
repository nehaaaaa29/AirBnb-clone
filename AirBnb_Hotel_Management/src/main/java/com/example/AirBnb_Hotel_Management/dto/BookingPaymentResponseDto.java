package com.example.AirBnb_Hotel_Management.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingPaymentResponseDto {
    private String sessionUrl;
}
