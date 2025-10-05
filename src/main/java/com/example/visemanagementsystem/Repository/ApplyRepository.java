package com.example.visemanagementsystem.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.visemanagementsystem.Model.Apply;

@Repository
public interface ApplyRepository extends JpaRepository<Apply,Integer> {
    // List<Apply> findByFirstname(String firstname);

    List<Apply> findByFirstnameAndStatus(String firstname, String status);

    Optional<Apply> findByFirstnameAndVisatypeAndCountry(String name, String visatype , String country);

    List<Apply> findByFirstname(String firstname);

    List<Apply> findByPayment(String payment);

    // public Object findByFirstName(String first_name);
}
