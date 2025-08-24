package com.milkbilling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.milkbilling.dao.CustomerDao;
import com.milkbilling.model.Customer;

@Service
public class CustomerService {
	@Autowired
	CustomerDao dao;

	public String addCustomer(Customer customer) {
		// TODO Auto-generated method stub
		
		int id=dao.addCustomer(customer);
		 
		 if (id > 0) {
			 
			 return "Customer registered successfully with ID: " + id;
			
		} else {
			
			
			return "Not Registerd";
		}
		
	}

	public String deleteCustomerById(int id) {
	
		
		
		if(dao.deleteCustomerById(id)) {
			return "Customer Deleted Succesfully";
		}
		else {
			
			return "Something Went Wrong";
			
		}
		
	}

	public String updateCustomer(int id,Customer customer) {
		// TODO Auto-generated method stub
		if(dao.updateCustomer(id,customer)) {
			
			return "updation completed";
			
		}else {
			return "updation failed";
		}
	
	}

	public Customer getCustomerById(int id) {
		// TODO Auto-generated method stub
		return dao.getCustomerById(id);
	}

}