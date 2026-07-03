/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class BudgetTransferForm {
	private long budgetTransferDetailID;
	private String account;
	private String description;
	private double acBalance;
	private double fromAmount;
	private double toAmount;
	private String indicator;

	public BudgetTransferForm() {
	}

	public BudgetTransferForm(long budgetTransferDetailID, String account, String description, double acBalance,
			double fromAmount, double toAmount, String indicator) {
		this.budgetTransferDetailID = budgetTransferDetailID;
		this.account = account;
		this.description = description;
		this.acBalance = acBalance;
		this.fromAmount = fromAmount;
		this.toAmount = toAmount;
		this.indicator = indicator;
	}

	/**
	 * @return the budgetTransferDetailID
	 */
	public long getBudgetTransferDetailID() {
		return budgetTransferDetailID;
	}

	/**
	 * @param budgetTransferDetailID the budgetTransferDetailID to set
	 */
	public void setBudgetTransferDetailID(long budgetTransferDetailID) {
		this.budgetTransferDetailID = budgetTransferDetailID;
	}

	/**
	 * @return the account
	 */
	public String getAccount() {
		return account;
	}

	/**
	 * @param account the account to set
	 */
	public void setAccount(String account) {
		this.account = account;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the acBalance
	 */
	public double getAcBalance() {
		return acBalance;
	}

	/**
	 * @param acBalance the acBalance to set
	 */
	public void setAcBalance(double acBalance) {
		this.acBalance = acBalance;
	}

	/**
	 * @return the fromAmount
	 */
	public double getFromAmount() {
		return fromAmount;
	}

	/**
	 * @param fromAmount the fromAmount to set
	 */
	public void setFromAmount(double fromAmount) {
		this.fromAmount = fromAmount;
	}

	/**
	 * @return the toAmount
	 */
	public double getToAmount() {
		return toAmount;
	}

	/**
	 * @param toAmount the toAmount to set
	 */
	public void setToAmount(double toAmount) {
		this.toAmount = toAmount;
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
		return "BudgetTransferForm [budgetTransferDetailID=" + budgetTransferDetailID + ", account=" + account
				+ ", description=" + description + ", acBalance=" + acBalance + ", fromAmount=" + fromAmount
				+ ", toAmount=" + toAmount + ", indicator=" + indicator + "]";
	}

}
