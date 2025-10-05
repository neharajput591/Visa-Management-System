package com.example.visemanagementsystem.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.visemanagementsystem.Model.Apply;
import com.example.visemanagementsystem.Repository.AdminRepository;
import com.example.visemanagementsystem.Repository.ApplyRepository;

@Service
public class AdminServices {

    @Autowired
    AdminRepository admRepo;

    @Autowired
    VisaServices vs;

    @Autowired
    ApplyRepository ar;

    public List<Apply> getallvisa(){
        return ar.findAll();
    }

         public Apply getById(int id){
        Optional<Apply> optional = ar.findById(id);
        Apply ap = null;
        if(optional.isPresent()){
            ap = optional.get();
        }
        else{
            throw new RuntimeException("Enquiry not found");

        }
        return ap;
    }

    
    public void deleteViaId(int id){
        ar.deleteById(id);
    }
    
}
