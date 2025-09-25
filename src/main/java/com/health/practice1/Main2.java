package com.health.practice1;

public class Main2 {
	public static void main(String[] args) {
		TaskManager tm = new TaskManager();
		
		// 10개의 작업 추가 (ImageProcessingTask 5개, DataAnalysisTask 5개)
		for(int i = 1; i <= 5; i++) {
			Task img = new ImageProcessingTask("img-" +  i);
			Task data = new DataAnalysisTask("data-" + i);
			tm.addTask(img);
			tm.addTask(data);
		}
		
		// 5개의 WorkerThread를 별도 스레드에서 시작
		Thread[] threads = new Thread[5];
		for(int i = 0; i < 5; i++) {
			WorkerThread workerThread = new WorkerThread(tm);
			threads[i] = new Thread(workerThread);
			threads[i].start();
		}
		
		// 모든 WorkerThread가 종료될 때까지 대기
		for(Thread thread : threads) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		// 결과 출력
		System.out.println("\n=== 작업 완료 결과 ===");
		System.out.println("총 작업 수: " + tm.getTotalTaskCount());
		System.out.println("완료된 작업 수: " + tm.getCompletedTaskCount());
		System.out.println("실패한 작업 수: " + tm.getFailedTaskCount());
	}
}
