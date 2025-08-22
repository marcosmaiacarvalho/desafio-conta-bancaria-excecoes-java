package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Account;
import model.exceptions.BusinessException;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		// O método 'createAccount' pode lançar exceções de entrada de dados,
		// mas para este exercício, o foco é tratar os erros de negócio.
		Account acc = createAccount(sc);

		System.out.println();
		System.out.print("Enter amount for withdraw: ");
		double amount = sc.nextDouble();

		// O bloco 'try' protege a operação de negócio que pode falhar.
		try {
			acc.withdraw(amount);
			System.out.printf("New balance: %.2f", acc.getBalance());
		}
		// O 'catch' captura a exceção de negócio e exibe a mensagem de erro para o
		// utilizador.
		catch (BusinessException e) {
			System.out.println("Withdraw error: " + e.getMessage());
		}

		sc.close();
	}

	// Método "fábrica" responsável por ler os dados e criar o objeto Account.
	private static Account createAccount(Scanner sc) {
		System.out.println("Enter account data");
		System.out.print("Number: ");
		int accountNumber = sc.nextInt();
		sc.nextLine(); // Limpeza de buffer do nextInt()
		System.out.print("Holder: ");
		String accountHolder = sc.nextLine();
		System.out.print("Initial balance: ");
		double accountInicialBalance = sc.nextDouble();
		System.out.print("Withdraw limit: ");
		double accountWithdrawLimit = sc.nextDouble();
		sc.nextLine(); // Limpeza de buffer do último nextDouble() para robustez futura.
		return new Account(accountNumber, accountHolder, accountInicialBalance, accountWithdrawLimit);
	}
}