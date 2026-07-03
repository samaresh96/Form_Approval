/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransportRequestPaymentDetail {

	@JsonProperty("transportRequestPaymentDetailID")
	private long transportRequestPaymentDetailId;
	private String account;
	private String description;
	private BigDecimal acBalance;
	private BigDecimal fromAmount;
	private BigDecimal toAmount;
	private String indicator;

	public TransportRequestPaymentDetail() {
	}

	public TransportRequestPaymentDetail(long transportRequestPaymentDetailId, String account, String description,
			BigDecimal acBalance, BigDecimal fromAmount, BigDecimal toAmount, String indicator) {
		this.transportRequestPaymentDetailId = transportRequestPaymentDetailId;
		this.account = account;
		this.description = description;
		this.acBalance = acBalance;
		this.fromAmount = fromAmount;
		this.toAmount = toAmount;
		this.indicator = indicator;
	}

	public long getTransportRequestPaymentDetailId() {
		return transportRequestPaymentDetailId;
	}

	public void setTransportRequestPaymentDetailId(long transportRequestPaymentDetailId) {
		this.transportRequestPaymentDetailId = transportRequestPaymentDetailId;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getAcBalance() {
		return acBalance;
	}

	public void setAcBalance(BigDecimal acBalance) {
		this.acBalance = acBalance;
	}

	public BigDecimal getFromAmount() {
		return fromAmount;
	}

	public void setFromAmount(BigDecimal fromAmount) {
		this.fromAmount = fromAmount;
	}

	public BigDecimal getToAmount() {
		return toAmount;
	}

	public void setToAmount(BigDecimal toAmount) {
		this.toAmount = toAmount;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "TransportRequestPaymentDetail [" + "transportRequestPaymentDetailId=" + transportRequestPaymentDetailId
				+ ", account=" + account + ", description=" + description + ", acBalance=" + acBalance + ", fromAmount="
				+ fromAmount + ", toAmount=" + toAmount + ", indicator=" + indicator + "]";
	}
}
