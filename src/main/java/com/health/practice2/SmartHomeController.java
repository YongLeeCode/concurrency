package com.health.practice2;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class SmartHomeController {
	private Map<String, SmartDevice> deviceMap = new ConcurrentHashMap<>();

	public void addDevice(SmartDevice device) {
		deviceMap.put(device.getId(), device);
	}

	public SmartDevice getDevice(String deviceId) {
		return deviceMap.get(deviceId);
	}

	public void executeCommand(String deviceId, DeviceCommand command) {
		SmartDevice device = deviceMap.get(deviceId);
		if (device != null) {
			command.execute(device);
		}
	}

	public void printAllDeviceStatus() {
		System.out.println("\n=== 모든 기기 상태 보고서 ===");
		for (SmartDevice device : deviceMap.values()) {
			System.out.println(device.getStatusReport());
		}
		System.out.println("========================\n");
	}
}
