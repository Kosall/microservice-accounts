package com.piseth.bank.account.service;

import java.util.List;

import com.piseth.bank.account.dto.AccountDTO;
import com.piseth.bank.account.entity.Account;

public interface AccountService {
	Account save(Account account);
	List<Account> get();
	Account getById(Long id);

}
