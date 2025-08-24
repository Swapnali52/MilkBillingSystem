package com.milkbilling.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.milkbilling.model.Customer;
import com.milkbilling.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
	
	@Autowired
	CustomerService service;
	
	@PostMapping("/add-Customer")
	public String addCustomer(@RequestBody Customer customer) {
		
		return service.addCustomer(customer);
		
	}
	
	@DeleteMapping("/delete-Customer/{id}")
	public String deleteCustomerById(@PathVariable int id){
		return service.deleteCustomerById(id);
		
		
		
	}
	
	@PutMapping("/update-Customer/{id}")
	public String updateCustomer(@PathVariable int id,@RequestBody Customer customer) {
		
		
		return service.updateCustomer(id,customer);
		
	}
	
	
	@GetMapping("/get-customer/{id}")
	public Customer getCustomerById(@PathVariable int id) {
		return service.getCustomerById(id);
		
	}
}