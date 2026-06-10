package com.piseth.bank.account.exceptions;

public class CustomerNotFound extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public CustomerNotFound(Long id) {
		super("Customer not found with Id :"+id);
	}

}
