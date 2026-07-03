/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentFormInfoListResp {
	
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<PaymentFormInfoResp> paymentInfoFormList;
	private List<UserResponse> userList;
	private List<UserRouteResponse> existingRouteList;
	private List<Locations> locationList;
	private List<GetPaymentFormDetailsResp> paymentFormDetailsList;
	
	public PaymentFormInfoListResp() {}
	
	public PaymentFormInfoListResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<PaymentFormInfoResp> paymentInfoFormList, List<UserResponse> userList, List<UserRouteResponse> existingRouteList, List<Locations> locationListList, List<GetPaymentFormDetailsResp> paymentFormDetailsList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.paymentInfoFormList = paymentInfoFormList;
		this.userList = userList;
		this.existingRouteList = existingRouteList;
		this.locationList = locationListList;
		this.paymentFormDetailsList = paymentFormDetailsList;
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

	public List<PaymentFormInfoResp> getPaymentInfoFormList() {
		return paymentInfoFormList;
	}

	public void setPaymentInfoFormList(List<PaymentFormInfoResp> paymentInfoFormList) {
		this.paymentInfoFormList = paymentInfoFormList;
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
	
	public List<GetPaymentFormDetailsResp> getPaymentFormDetailsList() {
		return paymentFormDetailsList;
	}

	public void setGrantFormDetailsList(List<GetPaymentFormDetailsResp> paymentFormDetailsList) {
		this.paymentFormDetailsList = paymentFormDetailsList;
	}


	@Override
	public String toString() {
	    return "GrantFormInfoListResp [" +
	            "success=" + success +
	            ", message=" + message +
	            ", accessedOn=" + accessedOn +
	            ", configList=" + configList +
	            ", lookupList=" + lookupList +
	            ", paymentInfoFormList=" + paymentInfoFormList +
	            ", paymentInfoFormList=" + paymentFormDetailsList +
	            ", userList=" + userList +
	            ", existingRouteList=" + existingRouteList +
	            ", locationList=" + locationList +
	            "]";
	}

}
