package com.jsp.spring.EcommerceJava.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.spring.EcommerceJava.Entity.Product;
import com.jsp.spring.EcommerceJava.Repository.ProductRepo;

@Repository
public class ProductDAO {
	@Autowired
    private ProductRepo pr;
    
    public Product saveProduct(Product p) {
      	return pr.save(p);
    }
}
