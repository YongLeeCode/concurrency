package com.health.practice2;

import java.util.List;
import java.util.Random;

import com.health.practice2.deviceCommand.LockDoorCommand;
import com.health.practice2.deviceCommand.SetBrightnessCommand;
import com.health.practice2.deviceCommand.SetTemperatureCommand;
import com.health.practice2.deviceCommand.TurnOffCommand;
import com.health.practice2.deviceCommand.TurnOnCommand;
import com.health.practice2.deviceCommand.UnlockDoorCommand;
import com.health.practice2.smartDevice.SmartDoor;
import com.health.practice2.smartDevice.SmartLight;
import com.health.practice2.smartDevice.SmartThermostat;

public class UserTask implements Runnable{
	private final List<String> devices;
	private final String userName;
	private final SmartHomeController controller;
	private final Random random = new Random();

	public UserTask(String userName, List<String> devices, SmartHomeController controller) {
		this.devices = devices;
		this.userName = userName;
		this.controller = controller;
	}

	public void run() {
		for(int i = 0; i < 10; i++) {
			String selectedDevice = devices.get(random.nextInt(devices.size()));
			SmartDevice device = controller.getDevice(selectedDevice);
			
			if(device == null) {
				System.out.println(userName + ": " + selectedDevice + " 기기를 찾을 수 없습니다.");
				continue;
			}

			DeviceCommand command = createRandomCommand(device);
			
			System.out.println(userName + "이(가) " + device.getName() + "에게 명령 실행 전");
			System.out.println("  " + device.getStatusReport());
			
			controller.executeCommand(selectedDevice, command);
			
			System.out.println(userName + "이(가) " + device.getName() + "에게 명령 실행 후");
			System.out.println("  " + device.getStatusReport());
			System.out.println();
		}
	}

	private DeviceCommand createRandomCommand(SmartDevice device) {
		if(device instanceof SmartDoor) {
			int commandType = random.nextInt(4) + 1;
			switch(commandType) {
				case 1: return new TurnOnCommand();
				case 2: return new TurnOffCommand();
				case 3: return new LockDoorCommand();
				case 4: return new UnlockDoorCommand();
				default: return new TurnOnCommand();
			}
		} else if(device instanceof SmartLight) {
			int commandType = random.nextInt(3) + 1;
			switch(commandType) {
				case 1: return new TurnOnCommand();
				case 2: return new TurnOffCommand();
				case 3: return new SetBrightnessCommand(random.nextInt(101));
				default: return new TurnOnCommand();
			}
		} else if(device instanceof SmartThermostat) {
			int commandType = random.nextInt(3) + 1;
			switch(commandType) {
				case 1: return new TurnOnCommand();
				case 2: return new TurnOffCommand();
				case 3: return new SetTemperatureCommand(18.0 + random.nextDouble() * 10.0);
				default: return new TurnOnCommand();
			}
		}
		return new TurnOnCommand();
	}
}
