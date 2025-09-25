package com.health.practice2.deviceCommand;

import com.health.practice2.DeviceCommand;
import com.health.practice2.SmartDevice;
import com.health.practice2.smartDevice.SmartThermostat;

public class SetTemperatureCommand implements DeviceCommand {
	private final double temperature;

	public SetTemperatureCommand(double temperature) {
		this.temperature = temperature;
	}

	@Override
	public void execute(SmartDevice device) {
		if(device instanceof SmartThermostat thermostat) {
			thermostat.setTemperature(temperature);
		}
	}
}
