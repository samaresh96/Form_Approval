/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TravelFormResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<UserResponse> userList;
	private List<LookupDetails> lookupList;
	private List<Locations> locationList;
	private List<UserRouteResponse> routeList;
	private List<TravelFormInfoResp> travelFormList;
	private List<TravelFormDetails> travelFormDetails;

	public TravelFormResp() {

	}

	public TravelFormResp(boolean success, String message, String accessedOn, List<UserResponse> userList,
			List<LookupDetails> lookupList, List<Locations> locationList, List<UserRouteResponse> routeList,
			List<TravelFormInfoResp> travelFormList, List<TravelFormDetails> travelFormDetails) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.userList = userList;
		this.lookupList = lookupList;
		this.locationList = locationList;
		this.routeList = routeList;
		this.travelFormList = travelFormList;
		this.travelFormDetails = travelFormDetails;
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

	public List<TravelFormInfoResp> getTravelFormList() {
		return travelFormList;
	}

	public void setTravelFormList(List<TravelFormInfoResp> travelFormList) {
		this.travelFormList = travelFormList;
	}

	public List<TravelFormDetails> getTravelFormDetails() {
		return travelFormDetails;
	}

	public void setTravelFormDetails(List<TravelFormDetails> travelFormDetails) {
		this.travelFormDetails = travelFormDetails;
	}

	@Override
	public String toString() {
		return "TravelFormResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", userList=" + userList + ", lookupList=" + lookupList + ", locationList=" + locationList
				+ ", routeList=" + routeList + ", travelFormList=" + travelFormList + ", travelFormDetails="
				+ travelFormDetails + "]";
	}

}
