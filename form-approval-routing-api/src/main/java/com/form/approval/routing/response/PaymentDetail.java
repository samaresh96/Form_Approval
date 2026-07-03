/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class PaymentDetail {
	private long id;
	private long formNo;
	private String fiscalYear;
	private String accountNo;
	private String amount;
	private String receipient;
	private String note;
	private String indicator;

	public PaymentDetail() {

	}

	public PaymentDetail(long id, long formNo, String fiscalYear, String accountNo, String amount, String receipient,
			String note) {

		this.id = id;
		this.formNo = formNo;
		this.fiscalYear = fiscalYear;
		this.accountNo = accountNo;
		this.amount = amount;
		this.receipient = receipient;
		this.note = note;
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

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getReceipient() {
		return receipient;
	}

	public void setReceipient(String receipient) {
		this.receipient = receipient;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "PaymentDetail [id=" + id + ", formNo=" + formNo + ", fiscalYear=" + fiscalYear + ", accountNo="
				+ accountNo + ", amount=" + amount + ", receipient=" + receipient + ", note=" + note + ", indicator="
				+ indicator + "]";
	}

}
