package com.health.practice1;

public interface Task {
	void execute() throws InterruptedException; // 작업 실행
	String getTaskId();
	TaskStatus getStatus();
	void setStatus(TaskStatus status);
}
