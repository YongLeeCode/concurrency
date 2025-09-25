package com.health.practice2.deviceCommand;

import com.health.practice2.DeviceCommand;
import com.health.practice2.SmartDevice;

public class TurnOffCommand implements DeviceCommand {
	public void execute(SmartDevice device) {
		device.turnOff();
	}
}
