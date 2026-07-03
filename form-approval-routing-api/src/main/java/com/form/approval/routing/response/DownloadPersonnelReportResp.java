/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DownloadPersonnelReportResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<PersonnelReportResp> downloadPersonnelReportList;

	public DownloadPersonnelReportResp() {
	}

	public DownloadPersonnelReportResp(boolean success, String message, String accessedOn,
			List<PersonnelReportResp> downloadPersonnelReportList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.downloadPersonnelReportList = downloadPersonnelReportList;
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
	 * @return the downloadPersonnelReportList
	 */
	public List<PersonnelReportResp> getDownloadPersonnelReportList() {
		return downloadPersonnelReportList;
	}

	/**
	 * @param downloadPersonnelReportList the downloadPersonnelReportList to set
	 */
	public void setDownloadPersonnelReportList(List<PersonnelReportResp> downloadPersonnelReportList) {
		this.downloadPersonnelReportList = downloadPersonnelReportList;
	}

	@Override
	public String toString() {
		return "DownloadPersonnelReportResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", downloadPersonnelReportList=" + downloadPersonnelReportList + "]";
	}

}
