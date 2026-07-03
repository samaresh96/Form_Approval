/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class EmailPoolData {
	private long id;
	private long formNo;
	private long formId;
	private long formRoutingId;
	private long transportRequestQuote;
	private String mailType;
	private String mailedTo;
	private String copiedTo;
	private String mailedOn;
	private String lastTriedOn;
	private int numberOfTimesTried;
	private String status;

	public EmailPoolData() {
	}

	public EmailPoolData(long id, long formNo, long formId, long formRoutingId, long transportRequestQuote,
			String mailType, String mailedTo, String copiedTo, String mailedOn, String lastTriedOn,
			int numberOfTimesTried, String status) {
		this.id = id;
		this.formNo = formNo;
		this.formId = formId;
		this.formRoutingId = formRoutingId;
		this.transportRequestQuote = transportRequestQuote;
		this.mailType = mailType;
		this.mailedTo = mailedTo;
		this.copiedTo = copiedTo;
		this.mailedOn = mailedOn;
		this.lastTriedOn = lastTriedOn;
		this.numberOfTimesTried = numberOfTimesTried;
		this.status = status;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public long getFormRoutingId() {
		return formRoutingId;
	}

	public void setFormRoutingId(long formRoutingId) {
		this.formRoutingId = formRoutingId;
	}

	public long getTransportRequestQuote() {
		return transportRequestQuote;
	}

	public void setTransportRequestQuote(long transportRequestQuote) {
		this.transportRequestQuote = transportRequestQuote;
	}

	public String getMailType() {
		return mailType;
	}

	public void setMailType(String mailType) {
		this.mailType = mailType;
	}

	public String getMailedTo() {
		return mailedTo;
	}

	public void setMailedTo(String mailedTo) {
		this.mailedTo = mailedTo;
	}

	public String getCopiedTo() {
		return copiedTo;
	}

	public void setCopiedTo(String copiedTo) {
		this.copiedTo = copiedTo;
	}

	public String getMailedOn() {
		return mailedOn;
	}

	public void setMailedOn(String mailedOn) {
		this.mailedOn = mailedOn;
	}

	public String getLastTriedOn() {
		return lastTriedOn;
	}

	public void setLastTriedOn(String lastTriedOn) {
		this.lastTriedOn = lastTriedOn;
	}

	public int getNumberOfTimesTried() {
		return numberOfTimesTried;
	}

	public void setNumberOfTimesTried(int numberOfTimesTried) {
		this.numberOfTimesTried = numberOfTimesTried;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "EmailPoolData [id=" + id + ", formNo=" + formNo + ", formId=" + formId + ", formRoutingId="
				+ formRoutingId + ", transportRequestQuote=" + transportRequestQuote + ", mailType=" + mailType
				+ ", mailedTo=" + mailedTo + ", copiedTo=" + copiedTo + ", mailedOn=" + mailedOn + ", lastTriedOn="
				+ lastTriedOn + ", numberOfTimesTried=" + numberOfTimesTried + ", status=" + status + "]";
	}

}
