package com.example.visemanagementsystem.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.visemanagementsystem.Model.Apply;
import com.example.visemanagementsystem.Model.Applyname;
import com.example.visemanagementsystem.Model.Paiduser;
import com.example.visemanagementsystem.Model.Register;
import com.example.visemanagementsystem.Model.extenddata;
import com.example.visemanagementsystem.Model.loguser;
import com.example.visemanagementsystem.Model.name;
import com.example.visemanagementsystem.Repository.ApplyRepository;
import com.example.visemanagementsystem.Repository.PaiduserRepository;
import com.example.visemanagementsystem.Repository.RegisterRepository;
import com.example.visemanagementsystem.Services.VisaServices;

@Controller
public class VisaController {

    @Autowired
    private RegisterRepository registerRepository;

    @Autowired
    ApplyRepository ar;

    @Autowired
    PaiduserRepository pr;

    @Autowired
    VisaServices vs;

    // @Autowired
    // private ApplyServices as;

    @GetMapping("/")
    public String start() {
        return "index";
    }

    @GetMapping("/userRegister")
    public String regist(Model model) {
        model.addAttribute("datareg", new Register());
        return "Reg1";
    }

    @PostMapping("/regform")
    public String saveUser(@ModelAttribute("datareg") Register a1) {
        vs.save(a1);
        return "Regsucc";
    }

    @GetMapping("/userlogin")
    public String loguser(Model model) {
        model.addAttribute("datalogin", new loguser());
        return "UserLogin";
    }
    // @PostMapping("/logdata")
    // public String loginUser(@ModelAttribute("datalogin") loguser l ,
    // @ModelAttribute("datareg") Register r)
    // {

    // }

    @PostMapping("/logdata")
    public String loginUser(@ModelAttribute("datalogin") loguser l, Model m) {
        Register r = registerRepository.findByUsername(l.getUname());
        if (r != null && l.getPass1().equals(r.getPassword())) {
            // Register r1 = l.getUname();
            // String r1 = r.getName();
            // String r2 = r.getUsername();
            // String r3 = r.getPassword();
            // m.addAttribute("l1",l.getUname());

            // m.addAttribute("nameforvisaview",new Applyname());

            return "logOption";
        } else {
            System.out.println("Please register yourself first or check credentials.");
            return "redirect:/userRegister";
        }
    }
    // working on it
    // @GetMapping("/changePassword")
    // public String changepass(Model model){

    // Register r = registerRepository.findByUsername(r.getUsername());
    // for(Register r1 : (r.getUsername())){

    // }
    // }

    // @GetMapping("/changePassword")
    // public String chpass(Model model){
    // model.addAttribute("chpass", new loguser());
    // return "changePassword";
    // }

    // @GetMapping("/changePassword/{id}")
    // public String chpassword(@PathVariable("id") int id, Model model) {

    // Register lu1 = vs.getById(id);
    // model.addAttribute("chpass", lu1);
    // return "changePassword";

    // }

    // @PostMapping("/changedata")
    // public String saveEnqu(@ModelAttribute("chpass") Register r) {

    // vs.save(r);
    // return "logOption";
    // }

    // @GetMapping("/changePassword")
    // public String change(Model model){
    // model.addAttribute("alldata", vs.getAlldata());
    // return "view";
    // }

    @GetMapping("/applyVisa")
    public String apply(Model model) {
        model.addAttribute("visadata", new Apply());
        return "applyforVisa";
    }

    @PostMapping("/visadetail")
    public String visadata(@ModelAttribute("visadata") Apply a) {
        vs.saveinapply(a);
        return "appliedSuccess";
    }

    @GetMapping("/logOption")
    public String afterapplypage(){
        return "logOption";
    }

    @GetMapping("/viewforname")
    public String viewapplyvisa(Model model){
        model.addAttribute("nameforvisaview", new Applyname());
        // model.addAttribute("nameforvisaview",new Applyname());
        return "viewforvisaapply";
    }

    @PostMapping("/viewAppliedVisa")
    public String viewvisapplied(Applyname a1,Model model) {
        List<Apply> a = ar.findByFirstname(a1.getFirstname());
        model.addAttribute("appliedvisa", a);
        return "viewappliedvisadata";

    }

    //  @GetMapping("/viewforname/l1")
    // public String viewapplyvisa(@ModelAttribute("l1") loguser l1,Model model){
        
    //     String n = l1.getUname();


    //     List<Apply> a = ar.findByFirstname(n);
    //     model.addAttribute("appliedvisa", a);
    //     return "viewappliedvisadata";
    // }



    

    // @GetMapping("/payAndGetVisa")
    // public String getvisa(Apply a,Model model){
    // Apply a1 = ar.findByName(a.getFirst_name())
    // .orElseThrow(() -> new RuntimeException("Apply not found"));

    // if("verified".equalsIgnoreCase(a1.getStatus())){
    // model.addAttribute("apply", a1);
    // return "payandgetvisa";
    // }
    // else{
    // return "error";
    // }
    // }

    @GetMapping("/payAndGetVisa")
    public String getname(Model model) {
        model.addAttribute("visaname", new name());
        return "dataforvisapay";
    }

    @PostMapping("/paygetwithoutextend")
    public String getvisa(@RequestParam String firstname, Model model) {
        List<Apply> a1 = ar.findByFirstnameAndStatus(firstname, "verified");

        if (a1 != null && !a1.isEmpty()) {
            model.addAttribute("applyList", a1);
            return "payandgetvisa";
        } else {
            return "error";
        }
    }

    @GetMapping("/paid/{id}")
    public String paymentdone(@PathVariable ("id") int id,Model model){
        // Optional<Apply> a = ar.findByFirstnameAndVisatypeAndCountry(a2.getFirstname(), a2.getVisatype(), a2.getCountry());
        //  pr.setFirstname(a.getFirstname());
        // vs.save(a);



        
        Apply app = vs.getByid(id);
        Paiduser p = new Paiduser();
        // p.setFirstname(app.getFirstname());
        // p.setLast_name(app.getLast_name());
        // p.setCountry(app.getCountry());
        // p.setVisa_type(app.getVisatype());
        // p.setPassport_id(app.getPassport_id());
        // p.setDays(app.getDays());
        app.setPayment("Successful");
        vs.savepaymentdetail(app);



        return "paidsuccess";
    }


   

    @GetMapping("/extendVisa")
    public String extend(Model model) {

        model.addAttribute("extendvisadata", new extenddata());
        return "extenddata";
    }

    @PostMapping("/extenddaysdata")
    public String extenddateapproval(@ModelAttribute("extendvisadata") extenddata ex,Model model){

        Optional<Apply> a1 = ar.findByFirstnameAndVisatypeAndCountry(ex.getFirstname(),ex.getVisatype(),ex.getCountry());
        model.addAttribute("updatedextenddata",new Apply());
        
        return "updateextenddata";
    }

    @PostMapping("/saveextenddata")
    public String update(@ModelAttribute("updatedextenddata") Apply a){
        vs.savevisaupdatedata(a);
        return "logOption";
    }

    



    // @GetMapping("/userRegister")
    // public String regist(Model model) {
    // model.addAttribute("datareg", new Register());
    // return "Reg1";
    // }

    // @PostMapping("/regform")
    // public String saveUser(@ModelAttribute("datareg") Register a1) {
    // vs.save(a1);
    // return "Regsucc";
    // }

    
    

}
