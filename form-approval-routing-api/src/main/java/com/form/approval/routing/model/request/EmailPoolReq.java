/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class EmailPoolReq {
	private String indicator;
	private String loggedInUserId;

	private Long emailPoolId;
	private Long formNo;
	private Long formId;
	private Long formRoutingId;
	private Long transportRequestQuote;
	private String mailType;
	private String formName;
	private String contractNo;
	private String formTitle;
	private Long initiatedBy;
	private String initiatedByName;
	private String initiatedOn;
	private String initiatorEmailId;
	private long approverId;
	private String approverName;
	private String approvedOn;
	private long nextApproverId;
	private String nextApproverName;
	private String nextApproverEmailId;

	private String copiedTo;
	private String mailedOn;
	private String lastTriedOn;
	private int numberOfTimesTried;
	private String status;
	private boolean finalised;
	private String formAbbr;
	private String formType;

	public EmailPoolReq() {

	}

	public EmailPoolReq(String indicator, String loggedInUserId, Long emailPoolId, Long formNo, Long formId,
			Long formRoutingId, Long transportRequestQuote, String mailType, String formName, String contractNo,
			String formTitle, Long initiatedBy, String initiatedByName, String initiatedOn, String initiatorEmailId,
			long approverId, String approverName, String approvedOn, long nextApproverId, String nextApproverName,
			String nextApproverEmailId, String copiedTo, String mailedOn, String lastTriedOn, int numberOfTimesTried,
			String status, boolean finalised,String formAbbr,String formType) {

		this.indicator = indicator;
		this.loggedInUserId = loggedInUserId;
		this.emailPoolId = emailPoolId;
		this.formNo = formNo;
		this.formId = formId;
		this.formRoutingId = formRoutingId;
		this.transportRequestQuote = transportRequestQuote;
		this.mailType = mailType;
		this.formName = formName;
		this.contractNo = contractNo;
		this.formTitle = formTitle;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.initiatedOn = initiatedOn;
		this.initiatorEmailId = initiatorEmailId;
		this.approverId = approverId;
		this.approverName = approverName;
		this.approvedOn = approvedOn;
		this.nextApproverId = nextApproverId;
		this.nextApproverName = nextApproverName;
		this.nextApproverEmailId = nextApproverEmailId;
		this.copiedTo = copiedTo;
		this.mailedOn = mailedOn;
		this.lastTriedOn = lastTriedOn;
		this.numberOfTimesTried = numberOfTimesTried;
		this.status = status;
		this.finalised = finalised;
		this.formAbbr = formAbbr;
		this.formType = formType;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public Long getEmailPoolId() {
		return emailPoolId;
	}

	public void setEmailPoolId(Long emailPoolId) {
		this.emailPoolId = emailPoolId;
	}

	public Long getFormNo() {
		return formNo;
	}

	public void setFormNo(Long formNo) {
		this.formNo = formNo;
	}

	public Long getFormId() {
		return formId;
	}

	public void setFormId(Long formId) {
		this.formId = formId;
	}

	public Long getFormRoutingId() {
		return formRoutingId;
	}

	public void setFormRoutingId(Long formRoutingId) {
		this.formRoutingId = formRoutingId;
	}

	public Long getTransportRequestQuote() {
		return transportRequestQuote;
	}

	public void setTransportRequestQuote(Long transportRequestQuote) {
		this.transportRequestQuote = transportRequestQuote;
	}

	public String getMailType() {
		return mailType;
	}

	public void setMailType(String mailType) {
		this.mailType = mailType;
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = formName;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public Long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(Long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getInitiatedByName() {
		return initiatedByName;
	}

	public void setInitiatedByName(String initiatedByName) {
		this.initiatedByName = initiatedByName;
	}

	public String getInitiatedOn() {
		return initiatedOn;
	}

	public void setInitiatedOn(String initiatedOn) {
		this.initiatedOn = initiatedOn;
	}

	public long getApproverId() {
		return approverId;
	}

	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	public String getApproverName() {
		return approverName;
	}

	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}

	public String getApprovedOn() {
		return approvedOn;
	}

	public void setApprovedOn(String approvedOn) {
		this.approvedOn = approvedOn;
	}

	public long getNextApproverId() {
		return nextApproverId;
	}

	public void setNextApproverId(long nextApproverId) {
		this.nextApproverId = nextApproverId;
	}

	public String getNextApproverName() {
		return nextApproverName;
	}

	public void setNextApproverName(String nextApproverName) {
		this.nextApproverName = nextApproverName;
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

	public boolean isFinalised() {
		return finalised;
	}

	public void setFinalised(boolean finalised) {
		this.finalised = finalised;
	}

	public String getInitiatorEmailId() {
		return initiatorEmailId;
	}

	public void setInitiatorEmailId(String initiatorEmailId) {
		this.initiatorEmailId = initiatorEmailId;
	}

	public String getNextApproverEmailId() {
		return nextApproverEmailId;
	}

	public void setNextApproverEmailId(String nextApproverEmailId) {
		this.nextApproverEmailId = nextApproverEmailId;
	}

	public String getFormAbbr() {
		return formAbbr;
	}

	public void setFormAbbr(String formAbbr) {
		this.formAbbr = formAbbr;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	@Override
	public String toString() {
		return "EmailPoolReq [indicator=" + indicator + ", loggedInUserId=" + loggedInUserId + ", emailPoolId="
				+ emailPoolId + ", formNo=" + formNo + ", formId=" + formId + ", formRoutingId=" + formRoutingId
				+ ", transportRequestQuote=" + transportRequestQuote + ", mailType=" + mailType + ", formName="
				+ formName + ", contractNo=" + contractNo + ", formTitle=" + formTitle + ", initiatedBy=" + initiatedBy
				+ ", initiatedByName=" + initiatedByName + ", initiatedOn=" + initiatedOn + ", initiatorEmailId="
				+ initiatorEmailId + ", approverId=" + approverId + ", approverName=" + approverName + ", approvedOn="
				+ approvedOn + ", nextApproverId=" + nextApproverId + ", nextApproverName=" + nextApproverName
				+ ", nextApproverEmailId=" + nextApproverEmailId + ", copiedTo=" + copiedTo + ", mailedOn=" + mailedOn
				+ ", lastTriedOn=" + lastTriedOn + ", numberOfTimesTried=" + numberOfTimesTried + ", status=" + status
				+ ", finalised=" + finalised + ", formAbbr=" + formAbbr + ", formType=" + formType + "]";
	}

	
}
