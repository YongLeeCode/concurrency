package com.health.practice2.deviceCommand;

import com.health.practice2.DeviceCommand;
import com.health.practice2.SmartDevice;
import com.health.practice2.smartDevice.SmartLight;

public class SetBrightnessCommand implements DeviceCommand {
	private final int brightnessLevel;

	public SetBrightnessCommand(int brightnessLevel) {
		this.brightnessLevel = brightnessLevel;
	}

	public void execute(SmartDevice device) {
		if(device instanceof SmartLight light) {
			light.setBrightness(brightnessLevel);
		}
	}
}
