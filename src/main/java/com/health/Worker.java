package com.health;

public class Worker implements Runnable{
	private SharedCounter counter;
	private int increments;

	public Worker(SharedCounter counter, int increments) {
		this.counter = counter;
		this.increments = increments;
	}

	@Override
	public void run() {
		for(int i = 0; i < increments; i++) {
			counter.increment();
		}
	}
}
