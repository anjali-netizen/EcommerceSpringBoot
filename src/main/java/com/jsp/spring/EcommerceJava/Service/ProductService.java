package com.jsp.spring.EcommerceJava.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring.EcommerceJava.DAO.ProductDAO;
import com.jsp.spring.EcommerceJava.DTO.ResponseStructure;
import com.jsp.spring.EcommerceJava.Entity.Product;

@Service
public class ProductService {
   @Autowired
   private ProductDAO pd;
   
   public ResponseEntity<ResponseStructure<Product>> saveProduct(Product p){
	   Product p1=pd.saveProduct(p);
	   ResponseStructure<Product> rs=new ResponseStructure<Product>();
	   rs.setStatusCode(HttpStatus.OK.value());
	   rs.setMessage("Product inserted successfully");
	   rs.setData(p1);
	   
	   return new ResponseEntity<ResponseStructure<Product>>(rs, HttpStatus.OK);
   }
}
