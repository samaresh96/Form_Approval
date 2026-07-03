/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DriverDetailsResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetDriverInfoResp> driverInfo;
	private List<DriverCountResp> driverCount;

	public DriverDetailsResp() {
	}

	public DriverDetailsResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetDriverInfoResp> driverInfo, List<DriverCountResp> driverCount) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.driverInfo = driverInfo;
		this.driverCount = driverCount;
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

	public List<DriverCountResp> getDriverCount() {
		return driverCount;
	}

	public void setDriverCount(List<DriverCountResp> driverCount) {
		this.driverCount = driverCount;
	}

	@Override
	public String toString() {
		return "DriverDetailsResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", driverInfo=" + driverInfo + ", driverCount=" + driverCount + "]";
	}

}
