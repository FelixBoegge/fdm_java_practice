package com.fdmgroup.reentrantLockDemo;

import java.util.concurrent.locks.ReentrantLock;

public class AssetPrices {

	private ReentrantLock pricesLock = new ReentrantLock();
	
	private double goldPrice;
	private double bitcoinPrice;
	
	public double getGoldPrice() {
		return goldPrice;
	}
	public void setGoldPrice(double goldPrice) {
		this.goldPrice = goldPrice;
	}
	public double getBitcoinPrice() {
		return bitcoinPrice;
	}
	public void setBitcoinPrice(double bitcoinPrice) {
		this.bitcoinPrice = bitcoinPrice;
	}
	public ReentrantLock getPricesLock() {
		return pricesLock;
	}
	
}
