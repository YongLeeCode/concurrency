package com.health;

public class Test1 {
	private int count = 0;

	// 메서드 레벨 동기화
	public synchronized void increment() {
		count++;
	}
	// public void increment() {
	// 	count++;
	// }

	// 블록 레벨 동기화
	public void incrementWithBlock() {
		synchronized(this) {
			count++;
		}
		// 여기는 동기화 안됨
	}

	public int getCount() {
		synchronized(this) {
			return count;
		}
	}
}
