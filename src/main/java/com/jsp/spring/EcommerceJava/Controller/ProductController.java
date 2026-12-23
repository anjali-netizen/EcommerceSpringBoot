package com.jsp.spring.EcommerceJava.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Product;
import com.jsp.spring.EcommerceJava.Service.ProductService;

@RestController
public class ProductController {
    @Autowired
    private ProductService ps;
    @PostMapping("/product")
    public ResponseEntity<ResponseStructure<Product>> saveProduct(@RequestBody Product p){
    	   return ps.saveProduct(p);
    }
    
}
