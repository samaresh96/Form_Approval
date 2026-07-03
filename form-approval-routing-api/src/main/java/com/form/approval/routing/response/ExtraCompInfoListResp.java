/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExtraCompInfoListResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<ExtraCompInfoResp> extraCompForm;
	private List<UserResponse> userList;
	private List<UserRouteResponse> existingRouteList;
	private List<Locations> locationList;
	private List<GetExtraCompFormDetailsResp> extraCompFormDetails;

	public ExtraCompInfoListResp() {
	}

	public ExtraCompInfoListResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<ExtraCompInfoResp> extraCompForm, List<UserResponse> userList, List<UserRouteResponse> existingRouteList,
			List<Locations> locationListList, List<GetExtraCompFormDetailsResp> extraCompFormDetails) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.extraCompForm = extraCompForm;
		this.userList = userList;
		this.existingRouteList = existingRouteList;
		this.locationList = locationListList;
		this.extraCompFormDetails = extraCompFormDetails;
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

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<ExtraCompInfoResp> getExtraCompForm() {
		return extraCompForm;
	}

	public void setExtraCompForm(List<ExtraCompInfoResp> extraCompForm) {
		this.extraCompForm = extraCompForm;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<UserRouteResponse> getExistingRouteList() {
		return existingRouteList;
	}

	public void setExistingRouteList(List<UserRouteResponse> existingRouteList) {
		this.existingRouteList = existingRouteList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public List<GetExtraCompFormDetailsResp> getExtraCompFormDetails() {
		return extraCompFormDetails;
	}

	public void setExtraCompFormDetails(List<GetExtraCompFormDetailsResp> extraCompFormDetails) {
		this.extraCompFormDetails = extraCompFormDetails;
	}
	
	@Override
	public String toString() {
		return "ExtraCompFormInfoListResp [" + "success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", extraCompForm=" + extraCompForm
				+ ", extraCompFormDetails=" + extraCompFormDetails + ", userList=" + userList + ", existingRouteList=" + existingRouteList + ", locationList=" + locationList + "]";
	}
}
