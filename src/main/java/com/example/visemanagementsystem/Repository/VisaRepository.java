package com.example.visemanagementsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.visemanagementsystem.Model.Register;


@Repository
public interface  VisaRepository extends JpaRepository<Register, Integer>{

    // void save(Register a1);
    
}
