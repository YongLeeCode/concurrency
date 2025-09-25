package com.health.practice2.smartDevice;

import com.health.practice2.DelayTime;
import com.health.practice2.SmartDeviceAbstract;

public class SmartThermostat extends SmartDeviceAbstract {
	private volatile double temperature;

	public SmartThermostat(String id, String name) {
		super(id, name);
		this.temperature = 22.0; // 기본 온도
	}

	public synchronized void setTemperature(double temp) {
		if (temp >= 18.0 && temp <= 28.0) {
			this.temperature = temp;
			simulateDelay();
		}
	}

	//현재 상태 문자열로 요약 변환
	@Override
	public String getStatusReport() {
		return String.format("[%s] %s - 상태: %s, 설정온도: %.1f°C", 
			id, name, isOn ? "켜짐" : "꺼짐", temperature);
	}

	// 딜레이 시간 타입 반환
	@Override
	protected DelayTime getDelayTimeType() {
		return DelayTime.THERMOSTAT;
	}
}
