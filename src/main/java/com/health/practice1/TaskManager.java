package com.health.practice1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class TaskManager {
	Map<String, Task> map = new HashMap<>();
	Queue<Task> q = new LinkedList<>();
	private int completedCount;
	private int failedCount;

	public synchronized void addTask(Task task) {
		task.setStatus(TaskStatus.PENDING);
		map.put(task.getTaskId(), task);
		q.add(task);
	}

	// 현재 PENDING 상태인 작업 중 하나를 가져와 PROCESSING 상태로 변경하고 반환합니다. 더 이상 PENDING 작업이 없으면 null을 반환합니다.
	public synchronized Task getNextPendingTask() {
		if(!q.isEmpty()) {
			Task t = q.poll();
			t.setStatus(TaskStatus.PROCESSING);
			return t;
		}
		return null;
	}

	// 특정 taskId를 가진 작업의 상태를 업데이트합니다. (예: COMPLETED 또는 FAILED)
	public synchronized void updateTaskStatus(String taskId, TaskStatus status) {
		map.get(taskId).setStatus(status);
		if(status == TaskStatus.COMPLETED) completedCount++;
		if(status == TaskStatus.FAILED) failedCount++;

	}

	public synchronized int getCompletedTaskCount() {
		return completedCount;
	}

	public synchronized int getFailedTaskCount() {
		return failedCount;
	}

	public synchronized int getTotalTaskCount() {
		return map.size();
	}
}
