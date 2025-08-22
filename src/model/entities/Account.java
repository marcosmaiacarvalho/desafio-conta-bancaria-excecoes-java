package model.entities;

import model.exceptions.BusinessException;

// Representa uma conta bancária com suas regras de negócio.
public class Account {

	private final int number;
	private final String holder;
	private double balance; // Mutável, pois o saldo muda com as operações.
	private final double withdrawLimit;

	public Account(int number, String holder, double balance, double withdrawLimit) {
		this.number = number;
		this.holder = holder;
		this.balance = balance;
		this.withdrawLimit = withdrawLimit;
	}

	// Adiciona um valor ao saldo.
	public void deposit(double amount) {
		balance += amount;
	}

	// Realiza um saque, após validar as regras de negócio.
	public void withdraw(double amount) {
		validateWithdraw(amount);
		balance -= amount;
	}

	// Método privado que centraliza as validações de saque.
	private void validateWithdraw(double amount) {
		if (amount > withdrawLimit) {
			// Lança uma exceção se o valor do saque exceder o limite.
			throw new BusinessException("The amount exceeds withdraw limit");
		}
		if (amount > balance) {
			// Lança uma exceção se não houver saldo suficiente.
			throw new BusinessException("Not enough balance");
		}
	}

	public double getBalance() {
		return balance;
	}
}