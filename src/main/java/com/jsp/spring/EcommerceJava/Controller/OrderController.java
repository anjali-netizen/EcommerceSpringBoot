package com.jsp.spring.EcommerceJava.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Orders;
import com.jsp.spring.EcommerceJava.Service.OrderService;

@RestController
public class OrderController {
	
  @Autowired
  private OrderService os;
  @PostMapping("/order")
  public ResponseEntity<ResponseStructure<Orders>> saveOrder(@RequestBody Orders o){
	  return os.saveProduct(o);
  }
}
