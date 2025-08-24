package com.milkbilling.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RateTable {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private double fat;
	private double snf;
	
	private double rate;

	public RateTable() {
		super();
	}

	public RateTable(int id, double fat, double snf, double rate) {
		super();
		this.id = id;
		this.fat = fat;
		this.snf = snf;
		this.rate = rate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	
	
	

}
