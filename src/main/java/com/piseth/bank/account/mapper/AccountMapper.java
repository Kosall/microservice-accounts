package com.piseth.bank.account.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.piseth.bank.account.dto.AccountDTO;
import com.piseth.bank.account.entity.Account;

@Component
public class AccountMapper {
	
	public Account toAccount(AccountDTO accountDTO) {
		Account account=new Account();
//		account.setAccountNumber(accountDTO.getAccountNumber());
		account.setAccountType(accountDTO.getAccountType());
		account.setBranchAddress(accountDTO.getBranchAddress());
		account.setCreatedAt(LocalDate.now());
		return account;
	}
	

}
