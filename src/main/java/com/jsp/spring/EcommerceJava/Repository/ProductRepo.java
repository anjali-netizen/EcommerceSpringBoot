package com.jsp.spring.EcommerceJava.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jsp.spring.EcommerceJava.Entity.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{
    public List<Product> findProductByCategory(String category);
    
    @Query("Select p from Product p where p.price< ?1")
    public List<Product> findProductPriceLessThanValue(double price);
}
