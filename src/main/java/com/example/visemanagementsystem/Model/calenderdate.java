package com.example.visemanagementsystem.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class calenderdate {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;
    
    LocalDate startDate;
    LocalDate lastDate;
    int days;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getLastDate() {
        return lastDate;
    }
    public void setLastDate(LocalDate lastDate) {
        this.lastDate = lastDate;
    }
    public int getDays() {
        return days;
    }
    public void setDays(int days) {
        this.days = days;
    }

    
}
