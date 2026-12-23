package com.jsp.spring.EcommerceJava.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.spring.EcommerceJava.Entity.Customer;
import com.jsp.spring.EcommerceJava.Repository.CustomerRepo;
@Repository
public class CustomerDAO {
    @Autowired
    private CustomerRepo cr;
    
    public Customer saveData(Customer c) {
    	    return cr.save(c);
    } 
    public List<Customer> getAllData(){
    	   return cr.findAll();
    }
    public Customer getData(int id) {
    	 Optional<Customer> op=cr.findById(id);
    	 if(op.isPresent()) {
    		 return op.get();
    	 }
    	 else {
    		 return null;
    	 }
    }
    public Customer updateData(Customer c) {
    	   Optional<Customer> op=cr.findById(c.getId());
    	   if(op.isPresent()) {
    		   return cr.save(c);
    	   }
    	   else {
    		   return null;
    	   }
    }
    public Customer deleteData(int id) {
    	    Optional<Customer> op=cr.findById(id);
    	    if(op.isPresent()) {
    	    	   Customer c=op.get();
    	    	  cr.delete(c);
    	    	  return c;
    	    }
    	    else {
    	    	   return null;
    	    }
    }
}
