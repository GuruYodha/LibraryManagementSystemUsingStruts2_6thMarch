package com.training.action;

import com.opensymphony.xwork2.ActionSupport;
import com.training.exception.InsufficientBalanceException;

public class BankAction extends ActionSupport {

	private String username;
	private String password;
	private int money;

	private int balance = 5000;

	public String execute() throws InsufficientBalanceException {

		if (money > balance) {
			throw new InsufficientBalanceException("Not enough balance");
		}

		balance -= money;

		return SUCCESS;

	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
