package com.jsp.spring.EcommerceJava.Exception;

public class OutOfStockException extends RuntimeException{
   public OutOfStockException(String message) {
	   super(message);
   }
}
