package com.health.practice2.smartDevice;

import com.health.practice2.DelayTime;
import com.health.practice2.SmartDeviceAbstract;

public class SmartDoor extends SmartDeviceAbstract {
	private volatile boolean isLocked;

	public SmartDoor(String id, String name) {
		super(id, name);
		this.isLocked = false;
	}

	public synchronized void lock() {
		this.isLocked = true;
		simulateDelay();
	}

	public synchronized void unlock() {
		this.isLocked = false;
		simulateDelay();
	}

	// 문의 경우 isOn은 열림/닫힘을 의미
	@Override
	public synchronized void turnOn() {
		this.isOn = true; // 열기
		simulateDelay();
	}

	@Override
	public synchronized void turnOff() {
		this.isOn = false; // 닫기
		simulateDelay();
	}
	
	public boolean isLocked() {
		return isLocked;
	}
	
	//현재 상태 문자열로 요약 변환
	@Override
	public String getStatusReport() {
		return String.format("[%s] %s - 상태: %s, 잠금: %s", 
			id, name, isOn ? "열림" : "닫힘", isLocked ? "잠김" : "열림");
	}

	// 딜레이 시간 타입 반환
	@Override
	protected DelayTime getDelayTimeType() {
		return DelayTime.DOOR;
	}
}
