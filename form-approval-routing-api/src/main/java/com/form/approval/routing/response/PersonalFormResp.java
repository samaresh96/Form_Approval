/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PersonalFormResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<UserResponse> userList;
	private List<LookupDetails> lookupList;
	private List<Locations> locationList;
	private List<UserRouteResponse> routeList;
	private List<PersonalFormResponse> personalFormList;
	private List<FileDetails> documentList;
	private List<GetActionFormApprovalStatusResp> approvalStatusList;

	public PersonalFormResp() {

	}

	public PersonalFormResp(boolean success, String message, String accessedOn, List<UserResponse> userList,
			List<LookupDetails> lookupList, List<Locations> locationList, List<UserRouteResponse> routeList,
			List<PersonalFormResponse> personalFormList, List<FileDetails> documentList, List<GetActionFormApprovalStatusResp> approvalStatusList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.userList = userList;
		this.lookupList = lookupList;
		this.locationList = locationList;
		this.routeList = routeList;
		this.personalFormList = personalFormList;
		this.documentList = documentList;
		this.approvalStatusList = approvalStatusList;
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

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	public List<PersonalFormResponse> getPersonalFormList() {
		return personalFormList;
	}

	public void setPersonalFormList(List<PersonalFormResponse> personalFormList) {
		this.personalFormList = personalFormList;
	}

	public List<FileDetails> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<FileDetails> documentList) {
		this.documentList = documentList;
	}

	public List<GetActionFormApprovalStatusResp> getApprovalStatusList() {
		return approvalStatusList;
	}

	public void setApprovalStatusList(List<GetActionFormApprovalStatusResp> approvalStatusList) {
		this.approvalStatusList = approvalStatusList;
	}

	@Override
	public String toString() {
		return "PersonalFormResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", userList=" + userList + ", lookupList=" + lookupList + ", locationList=" + locationList
				+ ", routeList=" + routeList + ", personalFormList=" + personalFormList + ", documentList=" + documentList + ", approvalStatusList=" + approvalStatusList + "]";
	}

}
