package com.fdmgroup.reentrantLockDemo;

public class ReentrantLockDemo2 {

	static AssetPrices assetPrices = new AssetPrices();
	
	public static void main(String[] args) {
		
		Thread updatePricesThread = new Thread(new Runnable() {

			@Override
			public void run() {
				System.out.println("update prices thread: starting to update prices");
				assetPrices.getPricesLock().lock();

				try {
					assetPrices.setBitcoinPrice(35000);	
					try {
						Thread.sleep(3000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					assetPrices.setGoldPrice(1950.89);
					System.out.println("update prices thread: update prices complete");
				} finally {
					assetPrices.getPricesLock().unlock();
				}
			}
			
		});
		
		Thread viewPricesThread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				
				while (true) {
					if (assetPrices.getPricesLock().tryLock()) {
						try {
							System.out.println("view prices thread: displaying current prices");
							System.out.println("bitcoin: "+assetPrices.getBitcoinPrice());
							System.out.println("gold: "+assetPrices.getGoldPrice());
							break;
						} finally {
							assetPrices.getPricesLock().unlock();
						}
					} else {
						System.out.println("view prices thread: waiting for current prices....");
						try {
							Thread.sleep(400);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}
			}
			
		});
		
		updatePricesThread.start();
		try {
			Thread.sleep(2);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		viewPricesThread.start();
		

	}

}