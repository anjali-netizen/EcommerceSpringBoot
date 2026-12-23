package com.jsp.spring.EcommerceJava.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.spring.EcommerceJava.Entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer>{
    public List<Customer> findCustomerByCity(String city);
}
