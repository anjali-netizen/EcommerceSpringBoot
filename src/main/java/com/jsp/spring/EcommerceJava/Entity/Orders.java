package com.jsp.spring.EcommerceJava.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Orders {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   
   private int id;
   private int quantity;
   private double totalAmount;
   private String status;
   
   @ManyToOne
   @JoinColumn(name="customerId")
   private Customer customer;
   
   @ManyToOne
   @JoinColumn(name="productId")
   private Product product;

   public int getId() {
	return id;
   }

   public void setId(int id) {
	this.id = id;
   }

   public int getQuantity() {
	return quantity;
   }

   public void setQuantity(int quantity) {
	this.quantity = quantity;
   }

   public double getTotalAmount() {
	return totalAmount;
   }

   public void setTotalAmount(double totalAmount) {
	this.totalAmount = totalAmount;
   }

   public String getStatus() {
	return status;
   }

   public void setStatus(String status) {
	this.status = status;
   }

   public Customer getCustomer() {
	return customer;
   }

   public void setCustomer(Customer customer) {
	this.customer = customer;
   }

   public Product getProduct() {
	return product;
   }

   public void setProduct(Product product) {
	this.product = product;
   }
   
}
