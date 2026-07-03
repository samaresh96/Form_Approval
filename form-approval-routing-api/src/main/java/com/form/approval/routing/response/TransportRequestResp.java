/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransportRequestResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	List<UserRouteResponse> routeList;
	List<Locations> locationList;
	private List<GetTransportInfoFormResp> transportRequestForm;
	private List<PaymentDetailsResponse> paymentDetailsResponse;
	private List<FileDetails> documentList;
	private List<GetApprovalStatusResp> approvalStatusList;
	private List<LookupDetails> lookupList;

	public TransportRequestResp() {
	}

	public TransportRequestResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<UserRouteResponse> routeList, List<Locations> locationList,
			List<GetTransportInfoFormResp> transportRequestForm, List<PaymentDetailsResponse> paymentDetailsResponse, List<FileDetails> documentList, List<GetApprovalStatusResp> approvalStatusList, List<LookupDetails> lookupList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.routeList = routeList;
		this.locationList = locationList;
		this.transportRequestForm = transportRequestForm;
		this.paymentDetailsResponse = paymentDetailsResponse;
		this.documentList = documentList;
		this.approvalStatusList = approvalStatusList;
		this.lookupList = lookupList;
	}

	public List<GetTransportInfoFormResp> getTransportRequestForm() {
		return transportRequestForm;
	}

	public void setTransportRequestForm(List<GetTransportInfoFormResp> transportRequestForm) {
		this.transportRequestForm = transportRequestForm;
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

	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}
	
	public List<PaymentDetailsResponse> getPaymentDetailsResponse() {
		return paymentDetailsResponse;
	}

	public void setPaymentDetailsResponse(List<PaymentDetailsResponse> paymentDetailsResponse) {
		this.paymentDetailsResponse = paymentDetailsResponse;
	}

	public List<FileDetails> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<FileDetails> documentList) {
		this.documentList = documentList;
	}

	public List<GetApprovalStatusResp> getApprovalStatusList() {
		return approvalStatusList;
	}

	public void setApprovalStatusList(List<GetApprovalStatusResp> approvalStatusList) {
		this.approvalStatusList = approvalStatusList;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	@Override
	public String toString() {
		return "TransportRequestResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", routeList=" + routeList + ", locationList=" + locationList
				+ ", transportRequestForm=" + transportRequestForm + ", paymentDetailsResponse="
				+ paymentDetailsResponse + ", documentList=" + documentList + ", approvalStatusList="
				+ approvalStatusList + ", lookupList=" + lookupList + "]";
	}
}
