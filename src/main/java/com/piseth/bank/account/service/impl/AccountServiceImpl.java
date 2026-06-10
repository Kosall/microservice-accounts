package com.piseth.bank.account.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.piseth.bank.account.entity.Account;
import com.piseth.bank.account.exceptions.CustomerNotFound;
import com.piseth.bank.account.repository.AccountRepository;
import com.piseth.bank.account.service.AccountService;
@Service
public class AccountServiceImpl implements AccountService {
	private AccountRepository accountRepository;
	

	@Override
	public Account save(Account account) {
		return accountRepository.save(account);
	}


	public AccountServiceImpl( AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}


	@Override
	public List<Account> get() {
		// TODO Auto-generated method stub
		return accountRepository.findAll();
	}


	@Override
	public Account getById(Long id) {
	
		return accountRepository.findById(id).orElseThrow(()->new CustomerNotFound(id));
	}

}
