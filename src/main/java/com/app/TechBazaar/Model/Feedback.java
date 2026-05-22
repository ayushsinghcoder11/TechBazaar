package com.app.TechBazaar.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Feedback {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = true)
	private Users user;
	
	@ManyToOne
	@JoinColumn(name="seller_id", nullable = true)
	private Users seller;
	
	@ManyToOne
	@JoinColumn(name = "product_id", nullable = true)
	private Products product;
	
	@ManyToOne
	@JoinColumn(name = "order_id")
	private Orders order;
	
	private  int rating;
	
	@Column(length = 1000)
	private String message;
	
	
	private String image;
	private LocalDateTime submitAt;
	private boolean active;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public Users getUser() {
		return user;
	}
	public void setUser(Users user) {
		this.user = user;
	}
	public Users getSeller() {
		return seller;
	}
	public void setSeller(Users seller) {
		this.seller = seller;
	}
	public Products getProduct() {
		return product;
	}
	public void setProduct(Products product) {
		this.product = product;
	}
	public Orders getOrder() {
		return order;
	}
	public void setOrder(Orders order) {
		this.order = order;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public LocalDateTime getSubmitAt() {
		return submitAt;
	}
	public void setSubmitAt(LocalDateTime submitAt) {
		this.submitAt = submitAt;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	
	
}
