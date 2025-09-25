package com.health.practice2;

public interface SmartDevice {
	//아이디 확인
	String getId();
	//기기 이름 확인
	String getName();
	//기기 켠다.
	void turnOn();
	//기기 끈다
	void turnOff();
	//켜져 있는지 확인
	boolean isOn();
	//현재 상태 문자열로 요약 변환
	String getStatusReport();
}
