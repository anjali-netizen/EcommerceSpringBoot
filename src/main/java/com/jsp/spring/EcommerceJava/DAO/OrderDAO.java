package com.jsp.spring.EcommerceJava.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.spring.EcommerceJava.Entity.Orders;
import com.jsp.spring.EcommerceJava.Repository.OrderRepo;

@Repository
public class OrderDAO {
  @Autowired
  private OrderRepo or;
  
  public Orders saveOrder(Orders o) {
	  return or.save(o);
  }
}
