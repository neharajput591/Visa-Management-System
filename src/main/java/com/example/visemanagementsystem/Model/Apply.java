package com.example.visemanagementsystem.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Apply {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;

    
    @Column(name = "first_name")
    String firstname;

    String mid_name;
    String last_name;
    String DOB;
    String Gender;
    String email;
    long phone;
    String country;

    @Column(name = "visa_type")
    String visatype;
 
    String passport_id;
    LocalDate issue_date;
    int days;

    LocalDate lastdate;

    String payment = "Null";

    String status="Pending";

    String visa ="Not Available";

      public String getPayment(){
        return payment;
    }

    public void setPayment(String payment){
        this.payment = payment;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public String getMid_name() {
        return mid_name;
    }
    public void setMid_name(String mid_name) {
        this.mid_name = mid_name;
    }
    public String getLast_name() {
        return last_name;
    }
    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }
    public String getDOB() {
        return DOB;
    }
    public void setDOB(String dOB) {
        DOB = dOB;
    }
    public String getGender() {
        return Gender;
    }
    public void setGender(String gender) {
        Gender = gender;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public long getPhone() {
        return phone;
    }
    public void setPhone(long phone) {
        this.phone = phone;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public String getVisatype() {
        return visatype;
    }
    public void setVisa_type(String visatype) {
        this.visatype = visatype;
    }
    public String getPassport_id() {
        return passport_id;
    }
    public void setPassport_id(String passport_id) {
        this.passport_id = passport_id;
    }
    public LocalDate getIssue_date() {
        return issue_date;
    }
    public void setIssue_date(LocalDate issue_date) {
        this.issue_date = issue_date;
    }
    public int getDays() {
        return days;
    }
    public void setDays(int days) {
        this.days = days;
    }

    public String getVisa() {
        return visa;
    }

    public void setVisa(String visa) {
        this.visa = visa;
    }
    
}
