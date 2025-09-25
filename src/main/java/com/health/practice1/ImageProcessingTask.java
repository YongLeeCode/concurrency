package com.health.practice1;

import java.util.Random;

public class ImageProcessingTask implements Task{
	Random random = new Random();
	private TaskStatus status;
	private String taskId;

	public ImageProcessingTask(String taskId) {
		this.taskId = taskId;
		this.status = TaskStatus.PENDING;
	}

	public void execute() throws InterruptedException {
		System.out.println("이미지 " + taskId + " 처리 중...");
		int r = random.nextInt(10);
		int delayTime = random.nextInt(2000) + 1000; // 1-3초 (1000-3000ms)
		Thread.sleep(delayTime);
		if(r >= 7) {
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
