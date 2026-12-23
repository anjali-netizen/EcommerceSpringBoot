package com.jsp.spring.EcommerceJava.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.spring.EcommerceJava.Entity.Orders;

public interface OrderRepo extends JpaRepository<Orders, Integer>{
     public Optional<Orders> findOrdersByCustomer_Id(int customerId);
     public List<Orders> findOrdersByStatus(String status);    
}
