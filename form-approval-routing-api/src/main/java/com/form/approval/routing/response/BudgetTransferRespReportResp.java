/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class BudgetTransferRespReportResp {
	private String formtype;
	private String id;
	private String title;
	private String justification;
	private String accountnumber;
	private String accountdescription;
	private String fromamount;
	private String toamount;

	public BudgetTransferRespReportResp() {
	}

	public BudgetTransferRespReportResp(String formtype, String id, String title, String justification,
			String accountnumber, String accountdescription, String fromamount, String toamount) {

		this.formtype = formtype;
		this.id = id;
		this.title = title;
		this.justification = justification;
		this.accountnumber = accountnumber;
		this.accountdescription = accountdescription;
		this.fromamount = fromamount;
		this.toamount = toamount;
	}

	/**
	 * @return the formtype
	 */
	public String getFormtype() {
		return formtype;
	}

	/**
	 * @param formtype the formtype to set
	 */
	public void setFormtype(String formtype) {
		this.formtype = formtype;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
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
	 * @return the accountnumber
	 */
	public String getAccountnumber() {
		return accountnumber;
	}

	/**
	 * @param accountnumber the accountnumber to set
	 */
	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}

	/**
	 * @return the accountdescription
	 */
	public String getAccountdescription() {
		return accountdescription;
	}

	/**
	 * @param accountdescription the accountdescription to set
	 */
	public void setAccountdescription(String accountdescription) {
		this.accountdescription = accountdescription;
	}

	/**
	 * @return the fromamount
	 */
	public String getFromamount() {
		return fromamount;
	}

	/**
	 * @param fromamount the fromamount to set
	 */
	public void setFromamount(String fromamount) {
		this.fromamount = fromamount;
	}

	/**
	 * @return the toamount
	 */
	public String getToamount() {
		return toamount;
	}

	/**
	 * @param toamount the toamount to set
	 */
	public void setToamount(String toamount) {
		this.toamount = toamount;
	}

	@Override
	public String toString() {
		return "BudgetTransferRespReportResp [formtype=" + formtype + ", id=" + id + ", title=" + title
				+ ", justification=" + justification + ", accountnumber=" + accountnumber + ", accountdescription="
				+ accountdescription + ", fromamount=" + fromamount + ", toamount=" + toamount + "]";
	}

}
