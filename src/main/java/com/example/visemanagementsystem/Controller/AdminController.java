package com.example.visemanagementsystem.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.visemanagementsystem.AdminModel.Admin;
import com.example.visemanagementsystem.Model.Apply;
import com.example.visemanagementsystem.Model.VisaCharges;
import com.example.visemanagementsystem.Model.calenderdate;
import com.example.visemanagementsystem.Repository.ApplyRepository;
import com.example.visemanagementsystem.Services.AdminServices;
import com.example.visemanagementsystem.Services.PaiduserServices;
import com.example.visemanagementsystem.Services.VisaChargesServices;
import com.example.visemanagementsystem.Services.VisaServices;
import com.example.visemanagementsystem.Services.calenderdateServices;

@Controller
public class AdminController {

    @Autowired
    AdminServices as;

    @Autowired 
    ApplyRepository ar;

     @Autowired
    VisaServices vs;

    @Autowired
    VisaChargesServices chargeservice;

    @Autowired
    calenderdateServices cds; 

    @Autowired
    PaiduserServices ps;

    @GetMapping("/option")
    public String indexOption(){
        return "homeOption";
    }
    
    @GetMapping("/adminlogin")
    public String adminindex(Model model){
        model.addAttribute("admindata",new Admin());
        return "adminIndex";
    }

    @PostMapping("/adlog")
    public String adminlogincheck(@ModelAttribute("admindata") Admin adm, Model model){

        String aduser = "admin123";
        String adpass = "192837";

        if(adm.getAdminUsername().equals(aduser) && adm.getAdminPassword().equals(adpass)){

            return "adminindexpage";

        }

        else{
            return "erroradmin";
        }

        // return "Login success";
    }

    @GetMapping("/checkAppliedVisa")
    public String allvisaapply(Model model){

        model.addAttribute("allvisa", as.getallvisa());
        return "adminviewvisa";

    }
       @GetMapping("FormForUpdate/{id}")
    public String updateForm(@PathVariable("id") int id, Model model) {

        Apply ap = as.getById(id);
        model.addAttribute("app", ap);
        return "updatestatusbyadmin";
    }

    @PostMapping("/adminvisadetail")
    public String visadata(@ModelAttribute("visadata") Apply a) {
        vs.saveinapply(a);
        return "adminindexpage";
    }

    @GetMapping("/deleteEnquiry/{id}")
    public String deleteThroughId(@PathVariable(value = "id") int id) {
        as.deleteViaId(id);
        return "adminindexpage";
    }

    @GetMapping("/ViewPayments")
    public String adminpaymentview(Model model){
        
        List<Apply> a = ar.findByPayment("Successful");
        // ps.save(a);
        model.addAttribute("a",a);
        return "viewallpaymentdonevisa";
    }

         @GetMapping("getvisa/{id}")
    public String getvisaafterpayment(@PathVariable("id") int id, Model model) {

        Apply paid = as.getById(id);
        model.addAttribute("app", paid);
        return "giveVisa";
    }


      @PostMapping("/approvedpayment")
    public String visapayment(@ModelAttribute("app") Apply a) {
        vs.saveinapply(a);
        return "adminindexpage";
    }


    @GetMapping("/UpdateVisaCharges")
    public String updatecharges(Model model){
        model.addAttribute("visacharge", chargeservice.getAlldata());
        return "UpdateCharges";
    }

    @GetMapping("updatecharge/{id}")
    public String changecharge(@PathVariable("id") int id,Model model){
        // VisaCharges charge = as.getById(id);
        VisaCharges charge = chargeservice.getById(id); 
        model.addAttribute("charge", charge);
        return "ChangeCharges";
    }

        @PostMapping("/updatedcharges")
    public String visacharge(@ModelAttribute("charge") VisaCharges a) {
        chargeservice.saveinvisacharge(a);
        return "adminindexpage";
    }




    @GetMapping("/watch")
    public String impnotice(Model model){
        List<String> notices = List.of(
        "Visa processing times may take up to 15 working days.",
        "New rules for Student Visa effective from Oct 2025.",
        "Last date to apply for Tourist Visa for Winter 2025 is 30th November.",
        "Medical certificate is mandatory for Work Visa applicants.",
        "System maintenance on 25 Sept from 12 AM – 3 AM."
    );
    model.addAttribute("notices", notices);
        return "notice";
    }


    @GetMapping("/calculate")
    public String charges(Model model){

        model.addAttribute("visacharge",chargeservice.getAlldata());

        return "VisaCharges";
    }

    @GetMapping("/calender")
    public String lastdate(Model model){

        model.addAttribute("dates", new calenderdate());

        return "calculatelastdate";
    }

    @PostMapping("/lastdate")
    public String calculatelast(@ModelAttribute("dates") calenderdate date,Model model ){

        // cds.setLastDate();
        // lastdate()
        LocalDate LastDate = cds.calculate(date.getStartDate(),date.getDays()); 
        // LastDate = setLastDate(LastDate);
        model.addAttribute("lastDate", LastDate);

        return "viewCalender";
    }


    
 
}
