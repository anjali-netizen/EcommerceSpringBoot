package com.jsp.spring.EcommerceJava.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Customer;
import com.jsp.spring.EcommerceJava.Entity.Product;

@ControllerAdvice
public class ExceptionHandling extends ResponseEntityExceptionHandler{
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ResponseStructure<Customer>> handlecustomer(CustomerNotFoundException ce){
    	ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
    	rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
    	rs.setMessage(ce.getMessage());
    	rs.setData(null);
    	
    	return new ResponseEntity<ResponseStructure<Customer>>(HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ResponseStructure<Product>> handleProduct(ProductNotFoundException pe){
    	ResponseStructure<Product> rs=new ResponseStructure<Product>();
    	rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
    	rs.setMessage(pe.getMessage());
    	rs.setData(null);
    	
    	return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ResponseStructure<Product>> handleOrder(OrderNotFoundException oe){
    	ResponseStructure<Product> rs=new ResponseStructure<Product>();
    	rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
    	rs.setMessage(oe.getMessage());
    	rs.setData(null);
    	
    	return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<ResponseStructure<Product>> handleStock(OutOfStockException se){
    	ResponseStructure<Product> rs=new ResponseStructure<Product>();
    	rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
    	rs.setMessage(se.getMessage());
    	rs.setData(null);
    	
    	return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.BAD_REQUEST);
    }
}
