/**
 * Copyright (c) 2010-2024 Contributors to the openHAB project
 *
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 */
package org.openhab.binding.sonoff.internal.handler;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.binding.sonoff.internal.communication.SonoffCommandMessage;
import org.openhab.binding.sonoff.internal.dto.commands.Thermostat;
import org.openhab.core.library.types.*;
import org.openhab.core.thing.ChannelUID;
import org.openhab.core.thing.Thing;
import org.openhab.core.types.Command;
import org.openhab.core.types.RefreshType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@link SonoffZigbeeDeviceTRVHandler} is responsible for updates and handling commands
 * to/from Zigbee Devices
 *
 * @author copas42 - Initial contribution
 */
@NonNullByDefault
public class SonoffZigbeeDeviceTRVHandler extends SonoffBaseZigbeeHandler {

    private final Logger logger = LoggerFactory.getLogger(SonoffZigbeeDeviceTRVHandler.class);

    public SonoffZigbeeDeviceTRVHandler(Thing thing) {
        super(thing);
    }

    @Override
    public void handleCommand(ChannelUID channelUID, Command command) {

        SonoffCommandMessage message = null;
        if (command instanceof RefreshType) {
            return;
        } else {
            switch (channelUID.getId()) {
                case "manTargetTemp":
                    // Set target Temperature Manual mode
                    if (command instanceof QuantityType) {
                        Thermostat targetTempCmp = new Thermostat();
                        Double targetTemp = ((QuantityType) command).doubleValue();
                        targetTempCmp.setManTargetTemp(targetTemp * 10);
                        message = new SonoffCommandMessage("manTargetTemp", this.deviceid, isLocalOut ? true : false,
                                targetTempCmp);
                    } else if (command instanceof DecimalType) {
                        Thermostat targetTempCmp = new Thermostat();
                        Double targetTemp = ((DecimalType) command).doubleValue();
                        targetTempCmp.setManTargetTemp(targetTemp);
                        message = new SonoffCommandMessage("manTargetTemp", this.deviceid, isLocalOut ? true : false,
                                targetTempCmp);
                    } else {
                        logger.warn("Unexpected command type {}", command.getClass().getCanonicalName());
                    }
                    break;
                case "workMode":
                    // Set working mode
                    if (command instanceof StringType) {
                        Thermostat workModeCmd = new Thermostat();
                        String workMode = ((StringType) command).toString();
                        workModeCmd.setWorkMode(workMode);
                        message = new SonoffCommandMessage("mode", this.deviceid, isLocalOut ? true : false,
                                workModeCmd);
                    } else if (command instanceof DecimalType) {
                        Thermostat workModeCmd = new Thermostat();
                        String workMode = ((DecimalType) command).toString();
                        workModeCmd.setWorkMode(workMode);
                        message = new SonoffCommandMessage("mode", this.deviceid, isLocalOut ? true : false,
                                workModeCmd);
                    } else {
                        logger.warn("Unexpected command type {}", command.getClass().getCanonicalName());
                    }
                    break;
                default:
                    logger.warn("Unknown channel id {}", channelUID.getId());
                    break;
            }
            if (message != null) {
                queueMessage(message);
            } else {
                logger.debug("Unable to send command as message was null for device {}, {}", this.deviceid,
                        channelUID.getId());
            }
        }
    }

    @Override
    public void updateDevice(SonoffDeviceState newDevice) {

        // Set temperature TRVZB (UUID 7017)
        if (this.getThing().getChannel("curTargetTemp") != null) {
            updateState("curTargetTemp", newDevice.getParameters().getCurTargetTemp());
        }
        if (this.getThing().getChannel("manTargetTemp") != null) {
            updateState("manTargetTemp", newDevice.getParameters().getManTargetTemp());
        }
        if (this.getThing().getChannel("autoTargetTemp") != null) {
            updateState("autoTargetTemp", newDevice.getParameters().getAutoTargetTemp());
        }
        if (this.getThing().getChannel("ecoTargetTemp") != null) {
            updateState("ecoTargetTemp", newDevice.getParameters().getEcoTargetTemp());
        }
        if (this.getThing().getChannel("workMode") != null) {
            updateState("workMode", newDevice.getParameters().getWorkMode());
        }

        // Battery and trigger time
        updateState("battery", newDevice.getParameters().getBatteryLevel());
        updateState("trigTime", newDevice.getParameters().getTrigTime());
        // Current temperature
        updateState("temperature", newDevice.getParameters().getTemperature());
        // Connections
        this.cloud = newDevice.getCloud();
        updateState("cloudOnline", this.cloud ? new StringType("Connected") : new StringType("Disconnected"));
        updateStatus();
    }

    @Override
    public void startTasks() {
    }

    @Override
    public void cancelTasks() {
    }
}
