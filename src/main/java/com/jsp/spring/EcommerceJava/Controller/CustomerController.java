package com.jsp.spring.EcommerceJava.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Customer;
import com.jsp.spring.EcommerceJava.Service.CustomerService;

@RestController
public class CustomerController {
   @Autowired
   private CustomerService cs;
   @PostMapping("/customer")
   public ResponseEntity<ResponseStructure<Customer>> saveData(@RequestBody Customer c){
	   return cs.saveData(c);
   }
   @GetMapping("/allcustomer")
   public ResponseEntity<ResponseStructure<List<Customer>>> getAllData(){
	   return cs.getAllData();
   }
   @GetMapping("/customer")
   public ResponseEntity<ResponseStructure<Customer>> getData(@RequestParam int id){
	   return cs.getData(id);
   }
   @PutMapping("/customer")
   public ResponseEntity<ResponseStructure<Customer>> updateData(@RequestBody Customer c){
	   return cs.updateData(c);
   }
   @DeleteMapping("/customer")
   public ResponseEntity<ResponseStructure<Customer>> deleteData(@RequestParam int id){
	   return cs.deleteData(id);
   }
}
