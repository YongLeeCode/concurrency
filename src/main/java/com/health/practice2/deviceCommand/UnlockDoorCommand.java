package com.health.practice2.deviceCommand;

import com.health.practice2.DeviceCommand;
import com.health.practice2.SmartDevice;
import com.health.practice2.smartDevice.SmartDoor;

public class UnlockDoorCommand implements DeviceCommand {
	public void execute(SmartDevice device) {
		if(device instanceof SmartDoor door) {
			door.unlock();
		}
	}
}
