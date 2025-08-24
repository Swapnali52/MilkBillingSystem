package com.milkbilling.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
@Table(
	    uniqueConstraints = {
	        @UniqueConstraint(columnNames = "email"),
	        @UniqueConstraint(columnNames = "mob")
	    }
	)
public class Customer {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int customer_id;
	private String name;
	@Email(message="invalid email format")
	private String email;
	@Size(min=10, max=10)
	private String mob;
	private String address;
	
	
	public Customer() {
		super();
	}


	public Customer(int customer_id, String name, String email, String mob, String address) {
		super();
		this.customer_id = customer_id;
		this.name = name;
		this.email = email;
		this.mob = mob;
		this.address = address;
	}


	public int getId() {
		return customer_id;
	}


	public void setId(int customer_id) {
		this.customer_id = customer_id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getMob() {
		return mob;
	}


	public void setMob(String mob) {
		this.mob = mob;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	@Override
	public String toString() {
		return "Customer [id=" + customer_id + ", name=" + name + "]";
	}
	
	
	
	
	
	
	

}