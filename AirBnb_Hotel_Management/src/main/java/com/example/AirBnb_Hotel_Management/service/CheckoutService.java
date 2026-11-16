package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.entity.Booking;

public interface CheckoutService {
    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);

}
