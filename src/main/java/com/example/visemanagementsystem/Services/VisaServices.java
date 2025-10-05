package com.example.visemanagementsystem.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.visemanagementsystem.Model.Apply;
import com.example.visemanagementsystem.Model.Register;
import com.example.visemanagementsystem.Model.loguser;
import com.example.visemanagementsystem.Repository.ApplyRepository;
import com.example.visemanagementsystem.Repository.RegisterRepository;
import com.example.visemanagementsystem.Repository.VisaRepository;
import com.example.visemanagementsystem.Repository.logRepository;

@Service
public class VisaServices {

    @Autowired
    VisaRepository vr;

    @Autowired
    logRepository vrl;

    @Autowired
    RegisterRepository vrr;

    @Autowired
    ApplyRepository ar;

    
    @Autowired
    RegisterRepository registerRepository;

    public void save(Register a1){
        // vr.save(a1);
        vrr.save(a1);
    }

    public void savepaymentdetail(Apply a1){

        ar.save(a1);

    }

    public void savevisaupdatedata(Apply a){
        ar.save(a);
    }

    // public loguser getByUserName(String uname){
    //     Optional<loguser> optional = vrl.findByUser(uname);
    //     loguser lu1 = null;
    //     if(optional.isPresent()){
    //         lu1 = optional.get();
    //     }
    //     else{
    //         throw new RuntimeException("Enquiry not found");

    //     }
    //     return lu1;
    // }

    public loguser getByUserName(String uname){
        return vrl.findByUname(uname)
            .orElseThrow(() -> new RuntimeException("User not found with username: " + uname));
    }

    
    
    // public void save(Register a1){
    //     vr.save(a1);
    // }

    public List<Register> getAlldata(){
        
        return registerRepository.findAll();
    }

    public void saveinapply(Apply a){
        ar.save(a);
    }

    // public String 

    public Register getById(int id) {
        Optional<Register> optional = vrr.findById(id);
        Register r = null;
        if(optional.isPresent()){
            r = optional.get();
        }
        else{
            throw new RuntimeException("Enquiry not found");

        }
        return r;
    }

     public Apply getByid(int id) {
        Optional<Apply> optional = ar.findById(id);
        Apply r = null;
        if(optional.isPresent()){
            r = optional.get();
        }
        else{
            throw new RuntimeException("Enquiry not found");

        }
        return r;
    }
}
