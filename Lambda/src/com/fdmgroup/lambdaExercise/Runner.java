package com.fdmgroup.lambdaExercise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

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
		
		
		// 1.2 Writing lambdas to implement functional interfaces
		// 1.
		Function<BankAccount, String> getAccountHolderAndBalance =
				account -> account.getAccountHolder() + ": " + account.getBalance();
		System.out.println(getAccountHolderAndBalance.apply(account3));
		System.out.println(getAccountHolderAndBalance.apply(account4));
		
		// 2.
		Function<BankAccount, Double> getAmountOfInterest =
				account -> account.getBalance() * account.getInterestRate() / 100;
		System.out.println(getAmountOfInterest.apply(account2));
		
		// 3.
		Function<BankAccount, Double> getAmountOfInterestOrZero =
				account -> (getAmountOfInterest.apply(account) > 0.0) ? getAmountOfInterest.apply(account) : 0.0;
		System.out.println(getAmountOfInterestOrZero.apply(account2));
		System.out.println(getAmountOfInterestOrZero.apply(account8));
			
		// 4.
		Predicate<BankAccount> isCurrentAccount =
				account -> account.getAccountType() == "current/checking";
		System.out.println(isCurrentAccount.test(account1));
		System.out.println(isCurrentAccount.test(account6));
		
		// 5.
		Predicate<BankAccount> isOverDrawn =
				account -> account.getBalance() < 0.0;
		System.out.println(isOverDrawn.test(account5));
		System.out.println(isOverDrawn.test(account7));
		
		// 6.
		BinaryOperator<BankAccount> compareBalance =
				(acc1, acc2) -> acc1.getBalance() > acc2.getBalance() ? acc1 : acc2;
		System.out.println(compareBalance.apply(account3, account4));
	
		// 7.
		Consumer<BankAccount> apply10PoundFee =
				(account) -> account.setBalance(account.getBalance() - 10);
		apply10PoundFee.accept(account2);
		apply10PoundFee.accept(account6);
		System.out.println(account2.getBalance());
		System.out.println(account6.getBalance());
		
		// 8.
		BiConsumer<BankAccount, Integer> applyXPoundFee =
				(account, amount) -> account.setBalance(account.getBalance() - amount);
		applyXPoundFee.accept(account1, 100);
		applyXPoundFee.accept(account5, 50);
		System.out.println(account1.getBalance());
		System.out.println(account5.getBalance());
		
		
		// 1.3. Writing lambdas for List methods
		List<BankAccount> accounts = new ArrayList<>(Arrays.asList(account1, account2, account3, account4, account5, account6, account7, account8));
//		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
//		accounts.forEach(apply10PoundFee);
//		System.out.println("-------------------------------------------");
//		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
//		accounts.removeIf(account -> account.getBalance() < -500.0);
//		System.out.println("-------------------------------------------");
//		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
//		accounts.removeIf(account -> account.getAccountType() == "savings");
//		System.out.println("-------------------------------------------");
//		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
		
		
		// 1.4 Writing lambdas for Comparators
		// 1.
		Comparator<BankAccount> compareByBalance =
				(acc1, acc2) -> acc2.getBalance().compareTo(acc1.getBalance());
		accounts.sort(compareByBalance);
		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
		System.out.println("-------------------------------------------");
		
		// 2.
		Comparator<BankAccount> compareByType =
				(acc1, acc2) -> acc1.getAccountType().compareTo(acc2.getAccountType());
		accounts.sort(compareByType);
		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
		System.out.println("-------------------------------------------");
		
		// 3.
		Comparator<BankAccount> compareByAccountNumber =
				(acc1, acc2) -> acc1.getAccountNumber().compareTo(acc2.getAccountNumber());
		accounts.sort(compareByAccountNumber);
		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
		System.out.println("-------------------------------------------");
		
		// 4.
		Comparator<BankAccount> compareByTypeThenByBalance = compareByType.thenComparing(compareByBalance);
		accounts.sort(compareByTypeThenByBalance);
		accounts.forEach(account -> System.out.println(account.getAccountNumber() + " " + account.getAccountHolder() + " " + account.getAccountType() + " " + account.getBalance()));
		System.out.println("-------------------------------------------");


		// 1.5 Writing lambdas for Map.merge()
		Map<Integer, Integer> numAccounts = new HashMap<>();
		BiFunction<Integer, Integer, Integer> addAccount =
				(currentValue, amountToAdd) -> currentValue + amountToAdd;
		for (BankAccount account : accounts) {
			numAccounts.merge(account.getBankCode(), 1, addAccount);
		}
		System.out.println(numAccounts);
		System.out.println("-------------------------------------------");
		
		Map<Integer, Double> sumBalanceForCode = new HashMap<>();
		BiFunction<Double, Double, Double> addBalance =
				(currentSumBalance, balanceToAdd) -> currentSumBalance + balanceToAdd;
		for (BankAccount account : accounts) {
			sumBalanceForCode.merge(account.getBankCode(), account.getBalance(), addBalance);
		}
		System.out.println(sumBalanceForCode);	
	}

}
