package com.milkbilling.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.milkbilling.model.Customer;

@Repository
public class CustomerDao {
	
	@Autowired
	SessionFactory factory;

	public int addCustomer(Customer customer) {
		
		
		Session session = factory.openSession();
		
		int id=(int) session.save(customer);
		session.beginTransaction().commit();;
	 
		System.out.println(id);
		
		// TODO Auto-generated method stub
		return id;
	}

	public boolean deleteCustomerById(int id) {		// TODO Auto-generated method stub
		
		Session session = factory.openSession();
		
		Customer c1 = (Customer) session.get(Customer.class, id);
		

		
		session.delete(c1);
		
		session.beginTransaction().commit();;
		
		return true;
		
		
	}

	public boolean updateCustomer(int id,Customer customer) {
		
		Session session = factory.openSession();
		
		Customer c1 = (Customer)session.get(Customer.class, id);
		
		c1.setEmail(customer.getEmail());
		
		session.save(c1);
		session.beginTransaction().commit();;
		return true;
	}

	public Customer getCustomerById(int id) {
		// TODO Auto-generated method stub
		
		
		Session session = factory.openSession();
		
		return session.get(Customer.class, id);
		
		
		
	}

}