package com.health.practice2;

public abstract class SmartDeviceAbstract implements SmartDevice {
	protected final String id;
	protected final String name;
	protected volatile boolean isOn;

	public SmartDeviceAbstract(String id, String name) {
		this.id = id;
		this.name = name;
		this.isOn = false;
	}

	//아이디 확인
	public String getId() {
		return id;
	}
	
	//기기 이름 확인
	public String getName() {
		return name;
	}
	
	//기기 켠다.
	public synchronized void turnOn() {
		this.isOn = true;
		simulateDelay();
	}
	
	//기기 끈다
	public synchronized void turnOff() {
		this.isOn = false;
		simulateDelay();
	}
	
	//켜져 있는지 확인
	public boolean isOn() {
		return isOn;
	}
	
	//현재 상태 문자열로 요약 변환 (하위 클래스에서 구현)
	public abstract String getStatusReport();

	// 각 기기 타입별 딜레이 시간을 반환하는 추상 메소드
	protected abstract DelayTime getDelayTimeType();

	// 딜레이 시뮬레이션
	protected void simulateDelay() {
		DelayTime delayType = getDelayTimeType();
		try {
			Thread.sleep(delayType.getRandomDelay());
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.out.println(getClass().getSimpleName() + " 딜레이 중단: " + e.getMessage());
		}
	}
}
