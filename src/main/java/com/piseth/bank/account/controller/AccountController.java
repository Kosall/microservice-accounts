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

import com.piseth.bank.account.dto.AccountDTO;
import com.piseth.bank.account.dto.CustomerDTO;
import com.piseth.bank.account.entity.Account;
import com.piseth.bank.account.entity.Customer;
import com.piseth.bank.account.mapper.AccountMapper;
import com.piseth.bank.account.mapper.CustomerMapper;
import com.piseth.bank.account.service.AccountService;
import com.piseth.bank.account.service.CustomerService;

@RequestMapping("api/account")
@RestController
public class AccountController {
	@Autowired
	private AccountService accountService;
	@Autowired
	private AccountMapper accountMapper;
	public AccountController(AccountService accountService,AccountMapper accountMapper) {
		this.accountService = accountService;
		this.accountMapper = accountMapper;
	}
	@PostMapping
	public ResponseEntity<Account>create(@RequestBody AccountDTO accountDTO){
		
		return ResponseEntity.ok(accountService.save(accountMapper.toAccount(accountDTO)));
	}
	@GetMapping
	public ResponseEntity<List<Account>> find(){
		
		return ResponseEntity.ok(accountService.get()) ;
	}
	@GetMapping("{id}")
	public ResponseEntity<Account>getById(@PathVariable Long id){
		return ResponseEntity.ok(accountService.getById(id));
	}

	

}
