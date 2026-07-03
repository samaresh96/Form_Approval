/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PurchasingFormInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<UserRouteResponse> routeList;
	private List<UserResponse> userInfoList;
	private List<Locations> locationList;
	private List<GetPurchasingFormResp> purchasingFormList;
	private List<GetPurchasingFormDetailsResp> purchaseFormDetails;

	public PurchasingFormInfoResp() {
	}

	public PurchasingFormInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<UserRouteResponse> routeList, List<UserResponse> userInfoList,
			List<Locations> locationList, List<GetPurchasingFormResp> purchasingFormList,
			List<GetPurchasingFormDetailsResp> purchaseFormDetails) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.routeList = routeList;
		this.userInfoList = userInfoList;
		this.locationList = locationList;
		this.purchasingFormList = purchasingFormList;
		this.purchaseFormDetails = purchaseFormDetails;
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

	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	public List<UserResponse> getUserInfoList() {
		return userInfoList;
	}

	public void setUserInfoList(List<UserResponse> userInfoList) {
		this.userInfoList = userInfoList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public List<GetPurchasingFormResp> getPurchasingFormList() {
		return purchasingFormList;
	}

	public void setPurchasingFormList(List<GetPurchasingFormResp> purchasingFormList) {
		this.purchasingFormList = purchasingFormList;
	}

	public List<GetPurchasingFormDetailsResp> getPurchaseFormDetails() {
		return purchaseFormDetails;
	}

	public void setPurchaseFormDetails(List<GetPurchasingFormDetailsResp> purchaseFormDetails) {
		this.purchaseFormDetails = purchaseFormDetails;
	}

	@Override
	public String toString() {
		return "PurchasingFormInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", routeList=" + routeList
				+ ", userInfoList=" + userInfoList + ", locationList=" + locationList + ", purchasingFormList="
				+ purchasingFormList + ", purchaseFormDetails=" + purchaseFormDetails + "]";
	}

}
