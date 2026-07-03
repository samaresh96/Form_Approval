/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ContractDetail {
	private long id;
	private long formNo;
	private String companyName;
	private String individual;
	private String contractPeriod;
	private String bidNo;
	private String accountNo;
	private String rate;
	private String amount;
	private String indicator;

	public ContractDetail() {

	}

	public ContractDetail(long id, long formNo, String companyName, String individual, String contractPeriod,
			String bidNo, String accountNo, String rate, String amount) {

		this.id = id;
		this.formNo = formNo;
		this.companyName = companyName;
		this.individual = individual;
		this.contractPeriod = contractPeriod;
		this.bidNo = bidNo;
		this.accountNo = accountNo;
		this.rate = rate;
		this.amount = amount;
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

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getIndividual() {
		return individual;
	}

	public void setIndividual(String individual) {
		this.individual = individual;
	}

	public String getContractPeriod() {
		return contractPeriod;
	}

	public void setContractPeriod(String contractPeriod) {
		this.contractPeriod = contractPeriod;
	}

	public String getBidNo() {
		return bidNo;
	}

	public void setBidNo(String bidNo) {
		this.bidNo = bidNo;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "ContractDetails [id=" + id + ", formNo=" + formNo + ", companyName=" + companyName + ", individual="
				+ individual + ", contractPeriod=" + contractPeriod + ", bidNo=" + bidNo + ", accountNo=" + accountNo
				+ ", rate=" + rate + ", amount=" + amount + ", indicator=" + indicator + "]";
	}

}
