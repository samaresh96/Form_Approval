/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

public class UpdateBudgetTransferFormReq {
	private String indicator;
	private long formNumber;
	private long formId;
	private String formTitle;
	private long routeId;
	private String budgetTrasferDt;
	private int costCenter;
	private String requestor;
	private String justification;
	private long initiatedBy;
	private String formStatus;
	private String fundStatus;
	private List<BudgetTransferForm> budgetTransferList;

	public UpdateBudgetTransferFormReq() {
	}

	public UpdateBudgetTransferFormReq(String indicator, long formNumber, long formId, String formTitle, long routeId,
			String budgetTrasferDt, int costCenter, String requestor, String justification, long initiatedBy,
			String formStatus, String fundStatus, List<BudgetTransferForm> budgetTransferList) {
		this.indicator = indicator;
		this.formNumber = formNumber;
		this.formId = formId;
		this.formTitle = formTitle;
		this.routeId = routeId;
		this.budgetTrasferDt = budgetTrasferDt;
		this.costCenter = costCenter;
		this.requestor = requestor;
		this.justification = justification;
		this.initiatedBy = initiatedBy;
		this.formStatus = formStatus;
		this.fundStatus = fundStatus;
		this.budgetTransferList = budgetTransferList;
	}

	/**
	 * @return the indicator
	 */
	public String getIndicator() {
		return indicator;
	}

	/**
	 * @param indicator the indicator to set
	 */
	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	/**
	 * @return the formNumber
	 */
	public long getFormNumber() {
		return formNumber;
	}

	/**
	 * @param formNumber the formNumber to set
	 */
	public void setFormNumber(long formNumber) {
		this.formNumber = formNumber;
	}

	/**
	 * @return the formId
	 */
	public long getFormId() {
		return formId;
	}

	/**
	 * @param formId the formId to set
	 */
	public void setFormId(long formId) {
		this.formId = formId;
	}

	/**
	 * @return the formTitle
	 */
	public String getFormTitle() {
		return formTitle;
	}

	/**
	 * @param formTitle the formTitle to set
	 */
	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	/**
	 * @return the routeId
	 */
	public long getRouteId() {
		return routeId;
	}

	/**
	 * @param routeId the routeId to set
	 */
	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	/**
	 * @return the budgetTrasferDt
	 */
	public String getBudgetTrasferDt() {
		return budgetTrasferDt;
	}

	/**
	 * @param budgetTrasferDt the budgetTrasferDt to set
	 */
	public void setBudgetTrasferDt(String budgetTrasferDt) {
		this.budgetTrasferDt = budgetTrasferDt;
	}

	/**
	 * @return the costCenter
	 */
	public int getCostCenter() {
		return costCenter;
	}

	/**
	 * @param costCenter the costCenter to set
	 */
	public void setCostCenter(int costCenter) {
		this.costCenter = costCenter;
	}

	/**
	 * @return the requestor
	 */
	public String getRequestor() {
		return requestor;
	}

	/**
	 * @param requestor the requestor to set
	 */
	public void setRequestor(String requestor) {
		this.requestor = requestor;
	}

	/**
	 * @return the justification
	 */
	public String getJustification() {
		return justification;
	}

	/**
	 * @param justification the justification to set
	 */
	public void setJustification(String justification) {
		this.justification = justification;
	}

	/**
	 * @return the initiatedBy
	 */
	public long getInitiatedBy() {
		return initiatedBy;
	}

	/**
	 * @param initiatedBy the initiatedBy to set
	 */
	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	/**
	 * @return the formStatus
	 */
	public String getFormStatus() {
		return formStatus;
	}

	/**
	 * @param formStatus the formStatus to set
	 */
	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	/**
	 * @return the fundStatus
	 */
	public String getFundStatus() {
		return fundStatus;
	}

	/**
	 * @param fundStatus the fundStatus to set
	 */
	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	/**
	 * @return the resubmittedStatus
	 */
	/**
	 * @return the budgetTransferList
	 */
	public List<BudgetTransferForm> getBudgetTransferList() {
		return budgetTransferList;
	}

	/**
	 * @param budgetTransferList the budgetTransferList to set
	 */
	public void setBudgetTransferList(List<BudgetTransferForm> budgetTransferList) {
		this.budgetTransferList = budgetTransferList;
	}

	@Override
	public String toString() {
		return "UpdateBudgetTransferFormReq [indicator=" + indicator + ", formNumber=" + formNumber + ", formId="
				+ formId + ", formTitle=" + formTitle + ", routeId=" + routeId + ", budgetTrasferDt=" + budgetTrasferDt
				+ ", costCenter=" + costCenter + ", requestor=" + requestor + ", justification=" + justification
				+ ", initiatedBy=" + initiatedBy + ", formStatus=" + formStatus + ", fundStatus=" + fundStatus
				+ ", budgetTransferList=" + budgetTransferList + "]";
	}

}
