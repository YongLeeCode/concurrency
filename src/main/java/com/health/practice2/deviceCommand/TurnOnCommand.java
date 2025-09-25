package com.health.practice2.deviceCommand;

import com.health.practice2.DeviceCommand;
import com.health.practice2.SmartDevice;

public class TurnOnCommand implements DeviceCommand {
	public void execute(SmartDevice device) {
		device.turnOn();
	}
}
