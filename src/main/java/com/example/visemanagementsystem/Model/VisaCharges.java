package com.example.visemanagementsystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class VisaCharges {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;

    String countryname;
    int price;
    String days;
    String visa_type;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCountryname() {
        return countryname;
    }
    public void setCountryname(String countryname) {
        this.countryname = countryname;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getDays() {
        return days;
    }
    // public void setDays(String days) {
    //     this.days = days;
    // }
    public String getVisa_type() {
        return visa_type;
    }
    public void setVisa_type(String visa_type) {
        this.visa_type = visa_type;
    }

    public void setDays(String days) {
        this.days = days;
    }

    
}
