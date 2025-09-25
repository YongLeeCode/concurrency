package com.health.practice1;

import java.util.Random;

public class DataAnalysisTask implements Task{
	Random random = new Random();
	private TaskStatus status;
	private String taskId;

	public DataAnalysisTask(String taskId) {
		this.taskId = taskId;
		this.status = TaskStatus.PENDING;
	}

	public void execute() throws InterruptedException {
		System.out.println("데이터 " + taskId + " 분석 중...");
		int r = random.nextInt(10);
		int delayTime = random.nextInt(1500) + 500; // 0.5-2초 (500-2000ms)
		Thread.sleep(delayTime);
		if(r >= 8) {
			status = TaskStatus.FAILED;
		} else {
			status = TaskStatus.COMPLETED;
		}
	}

	public String getTaskId() {
		return taskId;
	}

	public TaskStatus getStatus() {
		return this.status;
	}

	public void setStatus(TaskStatus status) {
		this.status = status;
	}
}
