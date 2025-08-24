package com.milkbilling.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class MilkRecord {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int entryId;
	
	@ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
    private Date date;
    private String shift; // "Morning" or "Evening"
    private double quantity;
    private double rate;
    private double fat;
    private double snf;
    private double totalRate;
	public int getEntryId() {
		return entryId;
	}
	public void setEntryId(int entryId) {
		this.entryId = entryId;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	public double getFat() {
		return fat;
	}
	public void setFat(double fat) {
		this.fat = fat;
	}
	public double getSnf() {
		return snf;
	}
	public void setSnf(double snf) {
		this.snf = snf;
	}
	public double getTotalRate() {
		return totalRate;
	}
	public void setTotalRate(double totalRate) {
		this.totalRate = totalRate;
	}
	
	@Override
	public String toString() {
		return "MilkRecord [entryId=" + entryId + ", customer=" + customer + ", date=" + date + ", shift=" + shift
				+ ", quantity=" + quantity + ", rate=" + rate + ", fat=" + fat + ", snf=" + snf + ", totalRate="
				+ totalRate + "]";
	}
	
	public MilkRecord(int entryId, Customer customer, Date date, String shift, double quantity, double rate, double fat,
			double snf, double totalRate) {
		super();
		this.entryId = entryId;
		this.customer = customer;
		this.date = date;
		this.shift = shift;
		this.quantity = quantity;
		this.rate = rate;
		this.fat = fat;
		this.snf = snf;
		this.totalRate = totalRate;
	}
	
	public MilkRecord() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	

//	public void setCustomer(int id) {
//		// TODO Auto-generated method stub
//		
//	}


	
	
	
	
}