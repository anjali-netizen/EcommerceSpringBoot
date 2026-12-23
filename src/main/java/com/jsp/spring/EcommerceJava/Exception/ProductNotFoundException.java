package com.jsp.spring.EcommerceJava.Exception;

public class ProductNotFoundException extends RuntimeException {
   public ProductNotFoundException(String message) {
	   super(message);
   }
}
