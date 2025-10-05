package com.example.visemanagementsystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class loguser {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;

    String uname;
    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    String pass1;

    public String getPass1() {
        return pass1;
    }

    public void setPass1(String pass1) {
        this.pass1 = pass1;
    }


    
}
