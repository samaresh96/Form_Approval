/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ConnectivityForm {
	private long connectivityFormDetailID;
	private String account;
	private String description;
	private double acBalance;
	private double fromAmount;
	private double toAmount;
	private String indicator;

	public ConnectivityForm() {
	}

	public ConnectivityForm(long connectivityFormDetailID, String account, String description, double acBalance,
			double fromAmount, double toAmount, String indicator) {
		this.connectivityFormDetailID = connectivityFormDetailID;
		this.account = account;
		this.description = description;
		this.acBalance = acBalance;
		this.fromAmount = fromAmount;
		this.toAmount = toAmount;
		this.indicator = indicator;
	}

	public long getConnectivityFormDetailID() {
		return connectivityFormDetailID;
	}

	public void setConnectivityFormDetailID(long connectivityFormDetailID) {
		this.connectivityFormDetailID = connectivityFormDetailID;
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

	public double getAcBalance() {
		return acBalance;
	}

	public void setAcBalance(double acBalance) {
		this.acBalance = acBalance;
	}

	public double getFromAmount() {
		return fromAmount;
	}

	public void setFromAmount(double fromAmount) {
		this.fromAmount = fromAmount;
	}

	public double getToAmount() {
		return toAmount;
	}

	public void setToAmount(double toAmount) {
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
		return "ConnectivityForm [connectivityFormDetailID=" + connectivityFormDetailID + ", account=" + account
				+ ", description=" + description + ", acBalance=" + acBalance + ", fromAmount=" + fromAmount
				+ ", toAmount=" + toAmount + ", indicator=" + indicator + "]";
	}
	

}
