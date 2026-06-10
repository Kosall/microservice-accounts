package com.piseth.bank.account.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.piseth.bank.account.dto.CustomerDTO;
import com.piseth.bank.account.entity.Customer;
import com.piseth.bank.account.mapper.CustomerMapper;
import com.piseth.bank.account.service.CustomerService;

@RequestMapping("api/customers")
@RestController
public class CustomerController {
	@Autowired
	private CustomerService customerService;
	@Autowired
	private CustomerMapper customerMapper;
	public CustomerController(CustomerService customerService, CustomerMapper customerMapper) {
		this.customerService = customerService;
		this.customerMapper = customerMapper;
	}
	@PostMapping
	public ResponseEntity<Customer>create(@RequestBody CustomerDTO customerDTO){
		
		return ResponseEntity.ok(customerService.save(customerMapper.toCustomer(customerDTO)));
	}
	@GetMapping
	public ResponseEntity<List<Customer>> find(){
		
		return ResponseEntity.ok(customerService.get()) ;
	}
	@GetMapping("{id}")
	public ResponseEntity<Customer>getById(@PathVariable Long id){
		return ResponseEntity.ok(customerService.getById(id));
	}

	

}
