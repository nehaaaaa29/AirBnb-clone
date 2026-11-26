package com.example.AirBnb_Hotel_Management.util;

import com.example.AirBnb_Hotel_Management.entity.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class AppUtils {
    public static User getCurrentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
