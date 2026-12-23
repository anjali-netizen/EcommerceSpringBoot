package com.jsp.spring.EcommerceJava.Exception;

public class OrderNotFoundException extends RuntimeException{
public OrderNotFoundException(String message) {
	super(message);
}
}
