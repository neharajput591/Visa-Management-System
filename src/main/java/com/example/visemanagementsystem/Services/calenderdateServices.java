package com.example.visemanagementsystem.Services;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

// @Service
@Service
public class calenderdateServices {

    public LocalDate calculate(LocalDate sd,int days ){

        int duration = days;
        LocalDate ld = sd.plusDays(duration);
        // setLastdate(ld);

        return ld;


    }
    
}
