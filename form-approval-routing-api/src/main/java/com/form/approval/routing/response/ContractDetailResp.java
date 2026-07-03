/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ContractDetailResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetContractDetailsResp> contractDetails;
	private long totalCount;
	private List<DriverList> driverList;
	private List<Locations> locationList;

	public ContractDetailResp() {
	}

	public ContractDetailResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetContractDetailsResp> contractDetails, long totalCount, List<DriverList> driverList,
			List<Locations> locationList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.contractDetails = contractDetails;
		this.totalCount = totalCount;
		this.driverList = driverList;
		this.locationList = locationList;
	}

	public List<GetContractDetailsResp> getContractDetails() {
		return contractDetails;
	}

	public void setContractDetails(List<GetContractDetailsResp> contractDetails) {
		this.contractDetails = contractDetails;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the accessedOn
	 */
	public String getAccessedOn() {
		return accessedOn;
	}

	/**
	 * @param accessedOn the accessedOn to set
	 */
	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	/**
	 * @return the configList
	 */
	public Map<?, ?> getConfigList() {
		return configList;
	}

	/**
	 * @param configList the configList to set
	 */
	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	/**
	 * @return the totalCount
	 */
	public long getTotalCount() {
		return totalCount;
	}

	/**
	 * @param totalCount the totalCount to set
	 */
	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	public List<DriverList> getDriverList() {
		return driverList;
	}

	public void setDriverList(List<DriverList> driverList) {
		this.driverList = driverList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	@Override
	public String toString() {
		return "ContractDetailResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", contractDetails=" + contractDetails + ", totalCount=" + totalCount
				+ ", driverList=" + driverList + ", locationList=" + locationList + "]";
	}

}
