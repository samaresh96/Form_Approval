/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class PurchaseDetails {
	private long purchaseId;
	private String awardItem;
	private String awardBid;
	private String awardDate;
	private double amount;
	private String accountNo;
	private String locService;
	private String indicator;

	public PurchaseDetails() {

	}

	public PurchaseDetails(long purchaseId, String awardItem, String awardBid, String awardDate, double amount,
			String accountNo, String locService, String indicator) {

		this.purchaseId = purchaseId;
		this.awardItem = awardItem;
		this.awardBid = awardBid;
		this.awardDate = awardDate;
		this.amount = amount;
		this.accountNo = accountNo;
		this.locService = locService;
		this.indicator = indicator;
	}

	/**
	 * @return the purchaseId
	 */
	public long getPurchaseId() {
		return purchaseId;
	}

	/**
	 * @param purchaseId the purchaseId to set
	 */
	public void setPurchaseId(long purchaseId) {
		this.purchaseId = purchaseId;
	}

	/**
	 * @return the awardItem
	 */
	public String getAwardItem() {
		return awardItem;
	}

	/**
	 * @param awardItem the awardItem to set
	 */
	public void setAwardItem(String awardItem) {
		this.awardItem = awardItem;
	}

	/**
	 * @return the awardBid
	 */
	public String getAwardBid() {
		return awardBid;
	}

	/**
	 * @param awardBid the awardBid to set
	 */
	public void setAwardBid(String awardBid) {
		this.awardBid = awardBid;
	}

	/**
	 * @return the awardDate
	 */
	public String getAwardDate() {
		return awardDate;
	}

	/**
	 * @param awardDate the awardDate to set
	 */
	public void setAwardDate(String awardDate) {
		this.awardDate = awardDate;
	}

	/**
	 * @return the amount
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

	/**
	 * @return the accountNo
	 */
	public String getAccountNo() {
		return accountNo;
	}

	/**
	 * @param accountNo the accountNo to set
	 */
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	/**
	 * @return the locService
	 */
	public String getLocService() {
		return locService;
	}

	/**
	 * @param locService the locService to set
	 */
	public void setLocService(String locService) {
		this.locService = locService;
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

	@Override
	public String toString() {
		return "PurchaseDetails [purchaseId=" + purchaseId + ", awardItem=" + awardItem + ", awardBid=" + awardBid
				+ ", awardDate=" + awardDate + ", amount=" + amount + ", accountNo=" + accountNo + ", locService="
				+ locService + ", indicator=" + indicator + "]";
	}

}
