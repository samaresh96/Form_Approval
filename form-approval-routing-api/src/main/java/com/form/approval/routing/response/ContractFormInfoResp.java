/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ContractFormInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<UserRouteResponse> routeList;
	private List<UserResponse> userInfoList;
	private List<Locations> locationList;
	private List<GetPurchasingFormResp> contractFormList;
	private List<GetContractFormDetailsResp> contractFormDetails;

	public ContractFormInfoResp() {
	}

	public ContractFormInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<UserRouteResponse> routeList, List<UserResponse> userInfoList,
			List<Locations> locationList, List<GetPurchasingFormResp> contractFormList,
			List<GetContractFormDetailsResp> contractFormDetails) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.routeList = routeList;
		this.userInfoList = userInfoList;
		this.locationList = locationList;
		this.contractFormList = contractFormList;
		this.contractFormDetails = contractFormDetails;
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
	 * @return the lookupList
	 */
	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	/**
	 * @param lookupList the lookupList to set
	 */
	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	/**
	 * @return the routeList
	 */
	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	/**
	 * @param routeList the routeList to set
	 */
	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	/**
	 * @return the userInfoList
	 */
	public List<UserResponse> getUserInfoList() {
		return userInfoList;
	}

	/**
	 * @param userInfoList the userInfoList to set
	 */
	public void setUserInfoList(List<UserResponse> userInfoList) {
		this.userInfoList = userInfoList;
	}

	/**
	 * @return the locationList
	 */
	public List<Locations> getLocationList() {
		return locationList;
	}

	/**
	 * @param locationList the locationList to set
	 */
	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	/**
	 * @return the contractFormList
	 */
	public List<GetPurchasingFormResp> getContractFormList() {
		return contractFormList;
	}

	/**
	 * @param contractFormList the contractFormList to set
	 */
	public void setContractFormList(List<GetPurchasingFormResp> contractFormList) {
		this.contractFormList = contractFormList;
	}

	/**
	 * @return the contractFormDetails
	 */
	public List<GetContractFormDetailsResp> getContractFormDetails() {
		return contractFormDetails;
	}

	/**
	 * @param contractFormDetails the contractFormDetails to set
	 */
	public void setContractFormDetails(List<GetContractFormDetailsResp> contractFormDetails) {
		this.contractFormDetails = contractFormDetails;
	}

	@Override
	public String toString() {
		return "ContractFormInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", routeList=" + routeList
				+ ", userInfoList=" + userInfoList + ", locationList=" + locationList + ", contractFormList="
				+ contractFormList + ", contractFormDetails=" + contractFormDetails + "]";
	}

}
