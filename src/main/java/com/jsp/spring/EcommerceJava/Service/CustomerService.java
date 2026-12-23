package com.jsp.spring.EcommerceJava.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring.EcommerceJava.DAO.CustomerDAO;
import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Customer;
import com.jsp.spring.EcommerceJava.Exception.CustomerNotFoundException;

@Service
public class CustomerService {
    @Autowired
    private CustomerDAO cd;
    
    public ResponseEntity<ResponseStructure<Customer>> saveData(Customer c){
    	   Customer c1=cd.saveData(c);
    	   ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
    	   rs.setStatusCode(HttpStatus.OK.value());
    	   rs.setMessage("Customer data inserted successfully");
    	   rs.setData(c1);
    	   
    	   return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.OK);
    }
    public ResponseEntity<ResponseStructure<List<Customer>>> getAllData(){
    	   List<Customer> li=cd.getAllData();
    	   ResponseStructure<List<Customer>> rs=new ResponseStructure<List<Customer>>();
    	   if(li.isEmpty()) {
    		   throw new CustomerNotFoundException("Customer not found");
    		   }
    	   else {
    		   rs.setStatusCode(HttpStatus.OK.value());
    		   rs.setMessage("All customers found");
    		   rs.setData(li);
    		   
    		   return new ResponseEntity<ResponseStructure<List<Customer>>>(rs, HttpStatus.OK);
    	   }
    }
    public ResponseEntity<ResponseStructure<Customer>> getData(int id){
    	   Customer c=cd.getData(id);
    	   ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
    	   if(c!=null) {
    		  rs.setStatusCode(HttpStatus.OK.value());
    		  rs.setMessage("Customer fetched");
    		  rs.setData(c);
    		  
    		  return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.OK);
    	   }
    	   else {
    		   throw new CustomerNotFoundException("No customer found");
    	   }
    }
    public ResponseEntity<ResponseStructure<Customer>> updateData(Customer c){
    	Customer cust=cd.updateData(c);  
    ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
    	  if(cust!=null) {
    		  rs.setStatusCode(HttpStatus.OK.value());
    		  rs.setMessage("customer details updated successfully");
    		  rs.setData(c);
    		  return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.OK);
    	  }
    	  else {
    		  throw new CustomerNotFoundException("No customer found");
    	  }
    }
    public ResponseEntity<ResponseStructure<Customer>> deleteData(int id){
    	    Customer c=cd.deleteData(id);
    	    ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
    	    if(c!=null) {
    	    	rs.setStatusCode(HttpStatus.OK.value());
    	    	rs.setMessage("customer record deleted");
    	    	rs.setData(c);
    	    	
    	    	return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.OK);
    	    }
    	    else {
    	    	   throw new CustomerNotFoundException("No customer found");
    	    }
    }
}
