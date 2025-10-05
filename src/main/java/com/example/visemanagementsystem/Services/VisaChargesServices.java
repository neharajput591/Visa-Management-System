package com.example.visemanagementsystem.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.visemanagementsystem.Model.Apply;
import com.example.visemanagementsystem.Model.VisaCharges;
import com.example.visemanagementsystem.Repository.VisaChargesRepository;

@Service
public class VisaChargesServices {

    @Autowired
    VisaChargesRepository chargerepo;

     public void saveinvisacharge(VisaCharges a){
        chargerepo.save(a);
    }

    public List<VisaCharges> getAlldata(){
        return chargerepo.findAll();
    }
    
        public VisaCharges getById(int id){
        Optional<VisaCharges> optional = chargerepo.findById(id);
        VisaCharges ap = null;
        if(optional.isPresent()){
            ap = optional.get();
        }
        else{
            throw new RuntimeException("Enquiry not found");

        }
        return ap;
    }
}
