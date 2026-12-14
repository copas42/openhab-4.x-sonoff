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
package org.openhab.binding.sonoff.internal.dto.commands;

import java.io.Serializable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * DTO for Thermostat (7017 TRVZB)
 *
 * @author copas42 - Initial contribution
 */
public class Thermostat extends AbstractCommand<Thermostat> implements Serializable {

    @SerializedName("manTargetTemp")
    @Expose
    private Double manTargetTemp;

    @SerializedName("workMode")
    @Expose
    private String workMode;

    private static final long serialVersionUID = 1205249120703729258L;

    public Double getManTargetTemp() {
        return manTargetTemp;
    }

    public void setManTargetTemp(Double manTargetTemp) {
        this.manTargetTemp = manTargetTemp;
    }

    public String getWorkMode() {
        return workMode;
    }

    public void setWorkMode(String workMode) {
        this.workMode = workMode;
    }

    @Override
    public Thermostat getCommand() {
        return this;
    }
}
