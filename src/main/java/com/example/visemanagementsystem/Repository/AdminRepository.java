package com.example.visemanagementsystem.Repository;

import org.springframework.stereotype.Repository;

import com.example.visemanagementsystem.AdminModel.Admin;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
    
}
