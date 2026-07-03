/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DashboardDetailsResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<DashboardDataResp> dashboardDetailsList;
	private List<DashboardCountResp> countList;
	private List<Locations> locationList;
	private List<LookupDetails> lookupList;

	public DashboardDetailsResp() {
	}

	public DashboardDetailsResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<DashboardDataResp> dashboardDetailsList, List<DashboardCountResp> countList,
			List<Locations> locationList, List<LookupDetails> lookupList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.dashboardDetailsList = dashboardDetailsList;
		this.countList = countList;
		this.locationList = locationList;
		this.lookupList = lookupList;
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

	public List<DashboardDataResp> getDashboardDetails() {
		return dashboardDetailsList;
	}

	public void setDashboardDetails(List<DashboardDataResp> dashboardDetailsList) {
		this.dashboardDetailsList = dashboardDetailsList;
	}

	public List<DashboardCountResp> getCountList() {
		return countList;
	}

	public void setCountList(List<DashboardCountResp> countList) {
		this.countList = countList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	@Override
	public String toString() {
		return "DashboardDetailsResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", dashboardDetailsList=" + dashboardDetailsList + ", countList="
				+ countList + ", locationList=" + locationList + ", lookupList=" + lookupList + "]";
	}

}
