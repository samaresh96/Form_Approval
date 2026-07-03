/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class QuoteDetailResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetQuoteDetailsResp> quoteDetails;
	private long totalCount;
	private List<Locations> locationList;
	private List<UserResponse> userList;

	public QuoteDetailResp() {
	}

	public QuoteDetailResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetQuoteDetailsResp> quoteDetails, long totalCount, List<Locations> locationList,
			List<UserResponse> userList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.quoteDetails = quoteDetails;
		this.totalCount = totalCount;
		this.locationList = locationList;
		this.userList = userList;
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

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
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
	 * @return the quoteDetails
	 */
	public List<GetQuoteDetailsResp> getQuoteDetails() {
		return quoteDetails;
	}

	/**
	 * @param quoteDetails the quoteDetails to set
	 */
	public void setQuoteDetails(List<GetQuoteDetailsResp> quoteDetails) {
		this.quoteDetails = quoteDetails;
	}

	/**
	 * @return the totalCount
	 */
	public long getTotalCount() {
		return totalCount;
	}

	/**
	 * @param totalCount the totalCount to set
	 */
	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	@Override
	public String toString() {
		return "QuoteDetailResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", quoteDetails=" + quoteDetails + ", totalCount=" + totalCount
				+ ", locationList=" + locationList + ", userList=" + userList + "]";
	}

}
