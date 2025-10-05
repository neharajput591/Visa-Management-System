package com.example.visemanagementsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.visemanagementsystem.Model.Register;

public interface RegisterRepository extends JpaRepository<Register, Integer> {

    public Register findByUsername(String uname);
    
}
