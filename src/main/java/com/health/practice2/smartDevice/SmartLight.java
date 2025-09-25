package com.health.practice2.smartDevice;

import com.health.practice2.DelayTime;
import com.health.practice2.SmartDeviceAbstract;

public class SmartLight extends SmartDeviceAbstract {
	private volatile int brightness;

	public SmartLight(String id, String name) {
		super(id, name);
		this.brightness = 0;
	}

	public synchronized void setBrightness(int level) {
		if (level < 0) level = 0;
		if (level > 100) level = 100;
		this.brightness = level;
		simulateDelay();
	}

	//현재 상태 문자열로 요약 변환
	@Override
	public String getStatusReport() {
		return String.format("[%s] %s - 상태: %s, 밝기: %d%%", 
			id, name, isOn ? "켜짐" : "꺼짐", brightness);
	}

	// 딜레이 시간 타입 반환
	@Override
	protected DelayTime getDelayTimeType() {
		return DelayTime.LIGHT;
	}
}
