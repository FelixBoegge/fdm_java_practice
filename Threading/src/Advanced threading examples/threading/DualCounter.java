package com.fdmgroup.threading;

public class DualCounter {

	private int count1;
	private int count2;

	private Object count1Lock;
	private Object count2Lock;
	
	
	public int getCount1() {
		return count1;
	}

	public int getCount2() {
		return count2;
	}

	public void incrementCount1() {
		synchronized(count1Lock) {
			count1++;
		}
	}

	public void decrementCount1() {
		synchronized(count1Lock) {
			count1--;
		}
	}

	public  void incrementCount2() {
		synchronized(count2Lock) {
			count2++;
		}
	}

	public  void decrementCount2() {
		synchronized(count2Lock) {
			count2--;
		}
	}

}
