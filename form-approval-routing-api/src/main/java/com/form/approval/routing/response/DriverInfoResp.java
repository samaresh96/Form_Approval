/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DriverInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetDriverInfoResp> driverInfo;

	public DriverInfoResp() {
	}

	public DriverInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetDriverInfoResp> driverInfo) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.driverInfo = driverInfo;
	}
	
	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	public List<GetDriverInfoResp> getDriverInfo() {
		return driverInfo;
	}

	public void setDriverInfo(List<GetDriverInfoResp> driverInfo) {
		this.driverInfo = driverInfo;
	}

	@Override
	public String toString() {
		return "DriverInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", driverInfo=" + driverInfo + "]";
	}
}
