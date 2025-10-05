package com.example.visemanagementsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.visemanagementsystem.Model.VisaCharges;

@Repository
public interface  VisaChargesRepository extends JpaRepository<VisaCharges, Integer> {
    
}
