package com.health;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
	private static final int BUFFER_SIZE = 5;
	private final Queue<Integer> queue = new LinkedList<>();
	private final int maxSize;

	public Main(int maxSize) {
		this.maxSize = maxSize;
	}

	public synchronized void produce(int item) throws InterruptedException {
		// 큐가 가득 찼으면 대기
		while (queue.size() == maxSize) {
			System.out.println("큐가 가득 찼어요! 생산자 대기 중...");
			wait(); // 다른 스레드가 notify() 호출할 때까지 대기
		}

		// 아이템 추가
		queue.add(item);
		System.out.println("생산: " + item + " (큐 크기: " + queue.size() + ")");

		// 소비자에게 알림
		notifyAll();
	}

	public synchronized int consume() throws InterruptedException {
		// 큐가 비었으면 대기
		while (queue.isEmpty()) {
			System.out.println("큐가 비었어요! 소비자 대기 중...");
			wait(); // 다른 스레드가 notify() 호출할 때까지 대기
		}

		// 아이템 꺼내기
		int item = queue.poll();
		System.out.println("소비: " + item + " (큐 크기: " + queue.size() + ")");

		// 생산자에게 알림
		notifyAll();
		return item;
	}

	public static void main(String[] args) {
		Main example = new Main(BUFFER_SIZE);

		// 생산자 스레드
		Thread producer = new Thread(() -> {
			try {
				for (int i = 0; i < 20; i++) {
					example.produce(i);
					Thread.sleep(300); // 생산 속도 조절
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		});

		// 소비자 스레드
		Thread consumer = new Thread(() -> {
			try {
				for (int i = 0; i < 20; i++) {
					example.consume();
					Thread.sleep(100); // 소비 속도 조절 (생산보다 느림)
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		});

		producer.start();
		consumer.start();
	}



	// public static void main(String[] args) throws InterruptedException {
	//
	// 	// //Test1
	// 	// Test1 counter = new Test1();
	// 	// Thread t1 = new Thread(() -> {
	// 	// 	for (int i = 0; i < 1000; i++) {
	// 	// 		counter.increment();
	// 	// 	}
	// 	// });
	// 	// Thread t2 = new Thread(() -> {
	// 	// 	for (int i = 0; i < 1000; i++) {
	// 	// 		counter.increment();
	// 	// 	}
	// 	// });
	// 	// t1.start();
	// 	// t2.start();
	// 	// t1.join();
	// 	// t2.join();
	// 	// System.out.println("최종 카운트: " + counter.getCount()); // 2000이 나와야 함
	//
	//
	//
	// 	// // SharedCounter(ReentrantLock)
	// 	// // 공유 자원: 여러 스레드가 접근하는 카운터 객체를 생성합니다.
	// 	// SharedCounter counter = new SharedCounter();
	// 	// // 스레드 풀을 생성합니다. 여기서는 10개의 스레드를 사용합니다.
	// 	// int numThreads = 10;
	// 	// // 각 스레드가 카운터를 몇 번 증가시킬지 설정합니다.
	// 	// int incrementsPerThread = 1000;
	// 	// ExecutorService executor = Executors.newFixedThreadPool(numThreads);
	// 	// // Worker 태스크를 스레드 풀에 제출합니다.
	// 	// // Worker 클래스는 Runnable을 구현하여 카운터 증가 작업을 수행합니다.
	// 	// for (int i = 0; i < numThreads; i++) {
	// 	// 	executor.execute(new Worker(counter, incrementsPerThread));
	// 	// }
	// 	// System.out.println("최종 카운트: " + counter.getCount());
	// 	// // 스레드 풀 종료를 요청하고, 모든 스레드가 종료될 때까지 대기합니다.
	// 	// executor.shutdown();
	// 	// executor.awaitTermination(1, TimeUnit.MINUTES);
	// 	// // 모든 작업이 완료된 후, 최종 카운트 값을 출력합니다.
	// 	// System.out.println("최종 카운트: " + counter.getCount());
	// }
}
