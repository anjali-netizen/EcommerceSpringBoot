package com.jsp.spring.EcommerceJava.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring.EcommerceJava.DAO.OrderDAO;
import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Orders;

@Service
public class OrderService {
   @Autowired
   private OrderDAO od;
   
   public ResponseEntity<ResponseStructure<Orders>> saveProduct(Orders o){
	   Orders o1=od.saveOrder(o);
	   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
	   rs.setStatusCode(HttpStatus.OK.value());
	   rs.setMessage("Order placed sucessfully");
	   rs.setData(o1);
	   
	   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
   }
}
