package com.piseth.bank.account.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.piseth.bank.account.entity.Customer;
import com.piseth.bank.account.exceptions.CustomerNotFound;
import com.piseth.bank.account.repository.CustomerRepository;
import com.piseth.bank.account.service.CustomerService;
@Service
public class CustomerServiceImpl implements CustomerService {
	private CustomerRepository customerRepository;
	

	@Override
	public Customer save(Customer customer) {
		return customerRepository.save(customer);
	}


	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}


	@Override
	public List<Customer> get() {
		// TODO Auto-generated method stub
		return customerRepository.findAll();
	}


	@Override
	public Customer getById(Long id) {
	
		return customerRepository.findById(id).orElseThrow(()->new CustomerNotFound(id));
	}

}
