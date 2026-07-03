/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class QuoteInfoResp {
	
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<Locations> locationList;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<GetQuoteInfoResp> quoteInfo;
	private List<DriverList> driverList;

	public QuoteInfoResp() {
	}

	public QuoteInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<Locations> locationListList, List<GetQuoteInfoResp> quoteInfo, List<DriverList> driverList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.locationList = locationListList;
		this.quoteInfo = quoteInfo;
		this.driverList = driverList;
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

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}
	
	public List<GetQuoteInfoResp> getQuoteInfo() {
		return quoteInfo;
	}

	public void setQuoteInfo(List<GetQuoteInfoResp> quoteInfo) {
		this.quoteInfo = quoteInfo;
	}

	public List<DriverList> getDriverList() {
		return driverList;
	}

	public void setDriverList(List<DriverList> driverList) {
		this.driverList = driverList;
	}

	
	
	@Override
	public String toString() {
		return "GrantFormInfoListResp [" + "success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", driverList=" + driverList
				+ ", quoteInfo=" + quoteInfo + ", locationList=" + locationList + "]";
	}

}
