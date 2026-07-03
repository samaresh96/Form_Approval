/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ActionFormReportResp {
	private String afType;
	private long afNo;
	private long routingNo;
	private String submitUser;
	private String submitDateTime;
	private String finalizedDateTime;
	private String afDesc;
	private String afStatus;
	private long afAttch;

	public ActionFormReportResp() {
	}

	public ActionFormReportResp(String afType, long afNo, long routingNo, String submitUser, String submitDateTime,
			String finalizedDateTime, String afDesc, String afStatus, long afAttch) {
		this.afType = afType;
		this.afNo = afNo;
		this.routingNo = routingNo;
		this.submitUser = submitUser;
		this.submitDateTime = submitDateTime;
		this.finalizedDateTime = finalizedDateTime;
		this.afDesc = afDesc;
		this.afStatus = afStatus;
		this.afAttch = afAttch;
	}

	/**
	 * @return the afType
	 */
	public String getAfType() {
		return afType;
	}

	/**
	 * @param afType the afType to set
	 */
	public void setAfType(String afType) {
		this.afType = afType;
	}

	/**
	 * @return the afNo
	 */
	public long getAfNo() {
		return afNo;
	}

	/**
	 * @param afNo the afNo to set
	 */
	public void setAfNo(long afNo) {
		this.afNo = afNo;
	}

	/**
	 * @return the routingNo
	 */
	public long getRoutingNo() {
		return routingNo;
	}

	/**
	 * @param routingNo the routingNo to set
	 */
	public void setRoutingNo(long routingNo) {
		this.routingNo = routingNo;
	}

	/**
	 * @return the submitUser
	 */
	public String getSubmitUser() {
		return submitUser;
	}

	/**
	 * @param submitUser the submitUser to set
	 */
	public void setSubmitUser(String submitUser) {
		this.submitUser = submitUser;
	}

	/**
	 * @return the submitDateTime
	 */
	public String getSubmitDateTime() {
		return submitDateTime;
	}

	/**
	 * @param submitDateTime the submitDateTime to set
	 */
	public void setSubmitDateTime(String submitDateTime) {
		this.submitDateTime = submitDateTime;
	}

	/**
	 * @return the afDesc
	 */
	public String getAfDesc() {
		return afDesc;
	}

	/**
	 * @param afDesc the afDesc to set
	 */
	public void setAfDesc(String afDesc) {
		this.afDesc = afDesc;
	}

	/**
	 * @return the afStatus
	 */
	public String getAfStatus() {
		return afStatus;
	}

	/**
	 * @param afStatus the afStatus to set
	 */
	public void setAfStatus(String afStatus) {
		this.afStatus = afStatus;
	}

	/**
	 * @return the afAttch
	 */
	public long getAfAttch() {
		return afAttch;
	}

	/**
	 * @param afAttch the afAttch to set
	 */
	public void setAfAttch(long afAttch) {
		this.afAttch = afAttch;
	}

	public String getFinalizedDateTime() {
		return finalizedDateTime;
	}

	public void setFinalizedDateTime(String finalizedDateTime) {
		this.finalizedDateTime = finalizedDateTime;
	}

	@Override
	public String toString() {
		return "ActionFormReportResp [afType=" + afType + ", afNo=" + afNo + ", routingNo=" + routingNo
				+ ", submitUser=" + submitUser + ", submitDateTime=" + submitDateTime + ", finalizedDateTime="
				+ finalizedDateTime + ", afDesc=" + afDesc + ", afStatus=" + afStatus + ", afAttch=" + afAttch + "]";
	}

}
