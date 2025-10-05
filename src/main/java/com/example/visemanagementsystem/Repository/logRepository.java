package com.example.visemanagementsystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.visemanagementsystem.Model.loguser;

@Repository
public interface logRepository extends JpaRepository<loguser, Integer>{
    
    Optional<loguser> findByUname(String uname);
}
