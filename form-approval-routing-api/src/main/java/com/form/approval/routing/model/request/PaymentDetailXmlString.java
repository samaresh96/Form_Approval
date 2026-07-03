/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.math.BigDecimal;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class PaymentDetailXmlString {

	@JacksonXmlProperty(localName = "paymentDetailsID")
	private long paymentDetailsId;

	private int fiscalYear;

	private String accountNo;

	private BigDecimal amount;

	private String receipient;

	private String note;

	private String indicator;

	public PaymentDetailXmlString() {
	}

	public PaymentDetailXmlString(long paymentDetailsId, int fiscalYear, String accountNo, BigDecimal amount,
			String receipient, String note, String indicator) {

		this.paymentDetailsId = paymentDetailsId;
		this.fiscalYear = fiscalYear;
		this.accountNo = accountNo;
		this.amount = amount;
		this.receipient = receipient;
		this.note = note;
		this.indicator = indicator;
	}

	public long getPaymentDetailsId() {
		return paymentDetailsId;
	}

	public void setPaymentDetailsId(long paymentDetailsId) {
		this.paymentDetailsId = paymentDetailsId;
	}

	public int getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(int fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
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
		return "PaymentDetailXmlString [" + "paymentDetailsId=" + paymentDetailsId + ", fiscalYear=" + fiscalYear
				+ ", accountNo=" + accountNo + ", amount=" + amount + ", receipient=" + receipient + ", note=" + note
				+ ", indicator=" + indicator + "]";
	}

}
