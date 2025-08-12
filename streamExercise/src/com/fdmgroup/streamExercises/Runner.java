package com.fdmgroup.streamExercises;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class Runner {

	public static void main(String[] args) {
		
		BankAccount account1 = new BankAccount(12345678, 987654, "Mr J Smith", "savings", 1.1, 25362.91);
		BankAccount account2 = new BankAccount(87654321, 234567, "Ms J Jones", "current/checking", 0.2, 550);
		BankAccount account3 = new BankAccount(74639572, 946284, "Dr T Williams", "savings", 1.1, 4763.32);
		BankAccount account4 = new BankAccount(94715453, 987654, "Ms S Taylor", "savings", 1.1, 10598.01);
		BankAccount account5 = new BankAccount(16254385, 234567, "Mr P Brown", "current/checking", 0.2, -195.74);
		BankAccount account6 = new BankAccount(38776543, 946284, "Ms F Davies", "current/checking", 0.2, -503.47);
		BankAccount account7 = new BankAccount(87609802, 987654, "Mr B Wilson", "savings", 1.1, 2.5);
		BankAccount account8 = new BankAccount(56483769, 234567, "Dr E Evans", "current/checking", 0.2, -947.72);
		
		List<BankAccount> accounts = new ArrayList<>(Arrays.asList(account1, account2, account3, account4, account5, account6, account7, account8));
		
		
		// 1.2 Use streams to find the following information
		// 1.
		Integer numCurrentCheckingAccounts = (int) accounts.stream().filter(account -> account.getAccountType() =="current/checking").count();
		// 2.
		Integer numOverdrawnAccounts = (int) accounts.stream().filter(account -> account.getBalance() < 0.0).count();
		// 3.
		OptionalDouble highestBalance = accounts.stream().mapToDouble(account -> account.getBalance()).max();
		// 4.
		OptionalDouble averageBalance = accounts.stream().mapToDouble(account -> account.getBalance()).average();
		// 5.
		OptionalDouble averageBalanceOfAccountsInCredit = accounts
				.stream()
				.filter(account -> account.getBalance() > 0.0)
				.mapToDouble(account -> account.getBalance())
				.average();
		// 6.
		Double sumOverdrafts = accounts
				.stream()
				.filter(account -> account.getBalance() < 0.0)
				.mapToDouble(account -> account.getBalance())
				.sum();
		// 7.
		Double sumDueInterest = accounts
				.stream()
				.filter(account -> account.getBalance() > 0.0)
				.mapToDouble(account -> account.getBalance() * account.getInterestRate() / 100)
				.sum();
		
		System.out.println("Number of 'current/checking' accounts: " + numCurrentCheckingAccounts);
		System.out.println("Number of overdrawn accounts:" + numOverdrawnAccounts);
		System.out.println("Highest balance: " + highestBalance);
		System.out.println("Average balance: " + averageBalance);
		System.out.println("Average balance of accounts in credit: " + averageBalanceOfAccountsInCredit);
		System.out.println("Sum of all overdrafts: " + sumOverdrafts);
		System.out.println("Sum of all due interests for accounts in credit: " + sumDueInterest);
		
		
		// 1.3 Use streams to do the following operations
		// 1.
		List<String> holdersOfOverdrawnAccounts = accounts
				.stream()
				.filter(account -> account.getBalance() < 0.0)
				.map(account -> account.getAccountHolder())
				.collect(Collectors.toList());
		// 2.
		accounts.stream()
		.filter(account -> account.getAccountType() == "savings")
		.forEach(account -> account.setInterestRate(1.3));
		// 3.
		accounts.stream()
		.filter(account -> account.getBankCode() == 234567)
		.forEach(account -> account.setBankCode(123456));
		// 4.
		List<BankAccount> accountsWithBankCode987654 = accounts.stream()
				.filter(account -> account.getBankCode() == 987654)
				.collect(Collectors.toList());
		// 5.
		List<BankAccount> accountsOfDr = accounts.stream()
				.filter(account -> account.getAccountHolder().startsWith("Dr"))
				.collect(Collectors.toList());
		
		System.out.println("Holders of overdrawn accounts: " + holdersOfOverdrawnAccounts);
		System.out.println("New interest rate for saving accounts: " + account1.getInterestRate());
		System.out.println("New BankCode: " + account2.getBankCode());
		System.out.println("Accounts with BankCode 987654: " + accountsWithBankCode987654);
		System.out.println("Accounts of holders with Dr title: " + accountsOfDr);
		
		
		// 1.4 Use the streams reduce() method to find the following
		// 1. The bank account with the highest balance
		BankAccount accountWithHighestBalance = accounts
				.stream()
				.reduce(account1, (a, b) -> a.getBalance() > b.getBalance() ? a : b);
		// 2. The bank account with the lowest balance for sort code 987654
		BankAccount accountWithLowestBalanceOfAccountsWithCode987654 = accounts
				.stream()
				.filter(account -> account.getBankCode() == 987654)
				.reduce(account1, (a, b) -> a.getBalance() > b.getBalance() ? b : a);
		
		System.out.println("Account with higest balance: " + accountWithHighestBalance);
		System.out.println("Account with lowest balance and BankCode 987654: " + accountWithLowestBalanceOfAccountsWithCode987654);
	}

}
