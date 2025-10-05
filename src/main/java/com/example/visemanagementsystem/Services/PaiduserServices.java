package com.example.visemanagementsystem.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.visemanagementsystem.Model.Apply;
import com.example.visemanagementsystem.Repository.PaiduserRepository;

@Service
public class PaiduserServices {

    @Autowired
    PaiduserRepository pr;

    
    public void save(List<Apply> a){

        // Apply a1 = a.get();
        // vr.save(a1);
        // pr.save(a1);
    }

    
}
