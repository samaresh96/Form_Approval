/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GeneralFormInfoListResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<GeneralInfoForm> generalInfoFormList;
	private List<UserResponse> userList;
	private List<UserRouteResponse> existingRouteList;
	List<UserFormInfoResp> formList;
	private List<Locations> locationList;
	
	public GeneralFormInfoListResp() {
		
	}
	
	public GeneralFormInfoListResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<GeneralInfoForm> generalInfoFormList, List<UserResponse> userList,
			List<UserFormInfoResp> formList, List<UserRouteResponse> existingRouteList, List<Locations> locationList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.generalInfoFormList = generalInfoFormList;
		this.userList = userList;
		this.formList = formList;
		this.existingRouteList = existingRouteList;
		this.locationList = locationList;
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

	public List<GeneralInfoForm> getAssignInfoFormList() {
		return generalInfoFormList;
	}

	public void setAssignInfoFormList(List<GeneralInfoForm> generalInfoFormList) {
		this.generalInfoFormList = generalInfoFormList;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<UserFormInfoResp> getFormList() {
		return formList;
	}

	public void setFormList(List<UserFormInfoResp> formList) {
		this.formList = formList;
	}
	
	public List<UserRouteResponse> getExistingRouteList() {
		return existingRouteList;
	}

	public void setxistingRouteList(List<UserRouteResponse> existingRouteList) {
		this.existingRouteList = existingRouteList;
	}
	
	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	@Override
	public String toString() {
		return "UserFormInfoListResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", existingRouteList=" + existingRouteList + ", generalInfoFormList="
				+ generalInfoFormList + ", userList=" + userList + ", formList=" + formList + ", locationList=" + locationList + "]";
	}

}
