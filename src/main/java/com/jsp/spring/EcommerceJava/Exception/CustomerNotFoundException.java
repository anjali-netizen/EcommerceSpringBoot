package com.jsp.spring.EcommerceJava.Exception;

public class CustomerNotFoundException extends RuntimeException{
      public CustomerNotFoundException(String message) {
    	  super(message);
      }
}
