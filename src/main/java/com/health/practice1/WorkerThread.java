package com.health.practice1;

public class WorkerThread implements Runnable{
	TaskManager taskManager;

	public WorkerThread(TaskManager tm) {
		this.taskManager = tm;
	}

	public void run() {
		Task task;
		while((task = taskManager.getNextPendingTask()) != null) {
			try {
				task.execute();
				taskManager.updateTaskStatus(task.getTaskId(), task.getStatus());
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		}
	}
}
