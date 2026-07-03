/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GrantFormInfoListResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<GrantFormInfoResp> grantFormList;
	private List<UserResponse> userList;
	private List<UserRouteResponse> existingRouteList;
	List<UserFormInfoResp> formList;
	private List<Locations> locationList;
	private List<GetGrantFormDetailsResp> grantFromDetails;

	public GrantFormInfoListResp() {
	}

	public GrantFormInfoListResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<GrantFormInfoResp> grantFormList, List<UserResponse> userList,
			List<UserFormInfoResp> formList, List<UserRouteResponse> existingRouteList,
			List<Locations> locationListList, List<GetGrantFormDetailsResp> grantFromDetails) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.grantFormList = grantFormList;
		this.userList = userList;
		this.formList = formList;
		this.existingRouteList = existingRouteList;
		this.locationList = locationListList;
		this.grantFromDetails = grantFromDetails;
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

	public void setExistingRouteList(List<UserRouteResponse> existingRouteList) {
		this.existingRouteList = existingRouteList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public List<GrantFormInfoResp> getGrantFormList() {
		return grantFormList;
	}

	public void setGrantFormList(List<GrantFormInfoResp> grantFormList) {
		this.grantFormList = grantFormList;
	}

	public List<GetGrantFormDetailsResp> getGrantFromDetails() {
		return grantFromDetails;
	}

	public void setGrantFromDetails(List<GetGrantFormDetailsResp> grantFromDetails) {
		this.grantFromDetails = grantFromDetails;
	}

	@Override
	public String toString() {
		return "GrantFormInfoListResp [" + "success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", grantFormList=" + grantFormList
				+ ", grantFromDetails=" + grantFromDetails + ", userList=" + userList + ", formList=" + formList
				+ ", existingRouteList=" + existingRouteList + ", locationList=" + locationList + "]";
	}
}
