/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetBudgetTransferFormDetailResp {
	private long id;
	private long formNo;
	private String account;
	private String description;
	private String acBalance;
	private String fromAmount;
	private String toAmount;

	public GetBudgetTransferFormDetailResp() {
	}

	public GetBudgetTransferFormDetailResp(long id, long formNo, String account, String description, String acBalance,
			String fromAmount, String toAmount) {
		this.id = id;
		this.formNo = formNo;
		this.account = account;
		this.description = description;
		this.acBalance = acBalance;
		this.fromAmount = fromAmount;
		this.toAmount = toAmount;
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the formNo
	 */
	public long getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo the formNo to set
	 */
	public void setFormNo(long formNo) {
		this.formNo = formNo;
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

	public String getAcBalance() {
		return acBalance;
	}

	public void setAcBalance(String acBalance) {
		this.acBalance = acBalance;
	}

	public String getFromAmount() {
		return fromAmount;
	}

	public void setFromAmount(String fromAmount) {
		this.fromAmount = fromAmount;
	}

	public String getToAmount() {
		return toAmount;
	}

	public void setToAmount(String toAmount) {
		this.toAmount = toAmount;
	}

	@Override
	public String toString() {
		return "GetBudgetTransferFormDetailResp [id=" + id + ", formNo=" + formNo + ", account=" + account
				+ ", description=" + description + ", acBalance=" + acBalance + ", fromAmount=" + fromAmount
				+ ", toAmount=" + toAmount + "]";
	}

}
