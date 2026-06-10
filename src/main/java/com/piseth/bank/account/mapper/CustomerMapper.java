package com.piseth.bank.account.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.piseth.bank.account.dto.CustomerDTO;
import com.piseth.bank.account.entity.Customer;

@Component
public class CustomerMapper {
	
	public Customer toCustomer(CustomerDTO customerDTO) {
		Customer customer=new Customer();
		customer.setName(customerDTO.getName());
		customer.setEmail(customerDTO.getEmail());
		customer.setMobileNumber(customerDTO.getMobileNumber());
		customer.setCreatedDate(LocalDate.now());
		return customer;
	}

}
