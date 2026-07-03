/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ContractDetails {
	private long contractDetailsID;
	private String companyName;
	private String individual;
	private int contractPeriod;
	private int bidNo;
	private String accountNo;
	private double rate;
	private double amount;
	private String indicator;

	public ContractDetails() {
	}

	public ContractDetails(long contractDetailsID, String companyName, String individual, int contractPeriod, int bidNo,
			String accountNo, double rate, double amount, String indicator) {
		this.contractDetailsID = contractDetailsID;
		this.companyName = companyName;
		this.individual = individual;
		this.contractPeriod = contractPeriod;
		this.bidNo = bidNo;
		this.accountNo = accountNo;
		this.rate = rate;
		this.amount = amount;
		this.indicator = indicator;
	}

	/**
	 * @return the contractDetailsID
	 */
	public long getContractDetailsID() {
		return contractDetailsID;
	}

	/**
	 * @param contractDetailsID the contractDetailsID to set
	 */
	public void setContractDetailsID(long contractDetailsID) {
		this.contractDetailsID = contractDetailsID;
	}

	/**
	 * @return the companyName
	 */
	public String getCompanyName() {
		return companyName;
	}

	/**
	 * @param companyName the companyName to set
	 */
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	/**
	 * @return the individual
	 */
	public String getIndividual() {
		return individual;
	}

	/**
	 * @param individual the individual to set
	 */
	public void setIndividual(String individual) {
		this.individual = individual;
	}

	/**
	 * @return the contractPeriod
	 */
	public int getContractPeriod() {
		return contractPeriod;
	}

	/**
	 * @param contractPeriod the contractPeriod to set
	 */
	public void setContractPeriod(int contractPeriod) {
		this.contractPeriod = contractPeriod;
	}

	/**
	 * @return the bidNo
	 */
	public int getBidNo() {
		return bidNo;
	}

	/**
	 * @param bidNo the bidNo to set
	 */
	public void setBidNo(int bidNo) {
		this.bidNo = bidNo;
	}

	/**
	 * @return the accountNo
	 */
	public String getAccountNo() {
		return accountNo;
	}

	/**
	 * @param accountNo the accountNo to set
	 */
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	/**
	 * @return the rate
	 */
	public double getRate() {
		return rate;
	}

	/**
	 * @param rate the rate to set
	 */
	public void setRate(double rate) {
		this.rate = rate;
	}

	/**
	 * @return the amount
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(double amount) {
		this.amount = amount;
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
		return "ContractDetails [contractDetailsID=" + contractDetailsID + ", companyName=" + companyName
				+ ", individual=" + individual + ", contractPeriod=" + contractPeriod + ", bidNo=" + bidNo
				+ ", accountNo=" + accountNo + ", rate=" + rate + ", amount=" + amount + ", indicator=" + indicator
				+ "]";
	}

}
