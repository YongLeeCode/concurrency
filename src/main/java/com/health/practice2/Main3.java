package com.health.practice2;

import java.util.ArrayList;
import java.util.List;

import com.health.practice2.smartDevice.SmartDoor;
import com.health.practice2.smartDevice.SmartLight;
import com.health.practice2.smartDevice.SmartThermostat;

public class Main3 {
	public static void main(String[] args) {
		System.out.println("=== 스마트 홈 제어 시스템 시작 ===");
		
		SmartHomeController controller = new SmartHomeController();
		List<String> deviceIds = new ArrayList<>();
		
		// 다양한 종류의 스마트 기기들 추가
		controller.addDevice(new SmartLight("Light-1", "거실 조명"));
		controller.addDevice(new SmartLight("Light-2", "침실 조명"));
		controller.addDevice(new SmartThermostat("Thermo-1", "거실 온도조절기"));
		controller.addDevice(new SmartDoor("Door-1", "현관문"));
		
		deviceIds.add("Light-1");
		deviceIds.add("Light-2");
		deviceIds.add("Thermo-1");
		deviceIds.add("Door-1");
		
		// 초기 상태 출력
		System.out.println("\n=== 초기 기기 상태 ===");
		controller.printAllDeviceStatus();
		
		// 3개의 UserTask 스레드 생성 및 시작
		Thread[] threads = new Thread[3];
		String[] userNames = {"Alice", "Bob", "Charlie"};
		
		for(int i = 0; i < 3; i++) {
			UserTask task = new UserTask(userNames[i], deviceIds, controller);
			threads[i] = new Thread(task);
			threads[i].start();
		}

		// 모든 스레드가 완료될 때까지 대기
		for(Thread thread : threads) {
			try {
				thread.join();
			} catch(InterruptedException e) {
				System.out.println("스레드 대기 중 중단: " + e.getMessage());
				Thread.currentThread().interrupt();
			}
		}

		// 최종 상태 출력
		System.out.println("=== 모든 사용자 작업 완료 ===");
		controller.printAllDeviceStatus();
		System.out.println("=== 스마트 홈 제어 시스템 종료 ===");
	}
}
