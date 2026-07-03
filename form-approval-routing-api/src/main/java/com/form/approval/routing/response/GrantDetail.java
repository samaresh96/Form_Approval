/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GrantDetail {
	private long id;
	private long formNo;
	private String fiscalYear;
	private String grantDescription;
	private String contactPeriod;
	private String grantAmount;
	private String receivingDept;
	private String accountNo;
	private String indicator;

	public GrantDetail() {

	}

	public GrantDetail(long id, long formNo, String fiscalYear, String grantDescription, String contactPeriod,
			String grantAmount, String receivingDept, String accountNo) {
		this.id = id;
		this.formNo = formNo;
		this.fiscalYear = fiscalYear;
		this.grantDescription = grantDescription;
		this.contactPeriod = contactPeriod;
		this.grantAmount = grantAmount;
		this.receivingDept = receivingDept;
		this.accountNo = accountNo;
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

	public String getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(String fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public String getGrantDescription() {
		return grantDescription;
	}

	public void setGrantDescription(String grantDescription) {
		this.grantDescription = grantDescription;
	}

	public String getContactPeriod() {
		return contactPeriod;
	}

	public void setContactPeriod(String contactPeriod) {
		this.contactPeriod = contactPeriod;
	}

	public String getGrantAmount() {
		return grantAmount;
	}

	public void setGrantAmount(String grantAmount) {
		this.grantAmount = grantAmount;
	}

	public String getReceivingDept() {
		return receivingDept;
	}

	public void setReceivingDept(String receivingDept) {
		this.receivingDept = receivingDept;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "GrantDetail [id=" + id + ", formNo=" + formNo + ", fiscalYear=" + fiscalYear + ", grantDescription="
				+ grantDescription + ", contactPeriod=" + contactPeriod + ", grantAmount=" + grantAmount
				+ ", receivingDept=" + receivingDept + ", accountNo=" + accountNo + ", indicator=" + indicator + "]";
	}

}
