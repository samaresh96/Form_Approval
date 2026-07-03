/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class PurchasingDetail {
	private long id;
	private long formNo;
	private String awardItem;
	private String awardBid;
	private String awardDt;
	private String amount;
	private String accountNo;
	private String locService;
	private String indicator;

	public PurchasingDetail() {

	}

	public PurchasingDetail(long id, long formNo, String awardItem, String awardBid, String awardDt, String amount,
			String accountNo, String locService) {

		this.id = id;
		this.formNo = formNo;
		this.awardItem = awardItem;
		this.awardBid = awardBid;
		this.awardDt = awardDt;
		this.amount = amount;
		this.accountNo = accountNo;
		this.locService = locService;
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

	public String getAwardItem() {
		return awardItem;
	}

	public void setAwardItem(String awardItem) {
		this.awardItem = awardItem;
	}

	public String getAwardBid() {
		return awardBid;
	}

	public void setAwardBid(String awardBid) {
		this.awardBid = awardBid;
	}

	public String getAwardDt() {
		return awardDt;
	}

	public void setAwardDt(String awardDt) {
		this.awardDt = awardDt;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getLocService() {
		return locService;
	}

	public void setLocService(String locService) {
		this.locService = locService;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "PurchasingDetail [id=" + id + ", formNo=" + formNo + ", awardItem=" + awardItem + ", awardBid="
				+ awardBid + ", awardDt=" + awardDt + ", amount=" + amount + ", accountNo=" + accountNo
				+ ", locService=" + locService + ", indicator=" + indicator + "]";
	}

}
