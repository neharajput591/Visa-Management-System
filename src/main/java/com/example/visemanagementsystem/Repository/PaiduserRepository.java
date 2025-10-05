package com.example.visemanagementsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.visemanagementsystem.Model.Apply;


@Repository
public interface PaiduserRepository extends  JpaRepository<Apply, Integer> {
    
}
