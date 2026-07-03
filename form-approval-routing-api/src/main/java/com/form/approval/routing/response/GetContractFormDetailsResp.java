/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetContractFormDetailsResp {
	private long id;
	private String companyName;
	private String individual;
	private int contractPeriod;
	private int bidNo;
	private String accountNo;
	private double rate;
	private double amount;

	public GetContractFormDetailsResp() {
	}

	public GetContractFormDetailsResp(long id, String companyName, String individual, int contractPeriod, int bidNo,
			String accountNo, double rate, double amount) {
		this.id = id;
		this.companyName = companyName;
		this.individual = individual;
		this.contractPeriod = contractPeriod;
		this.bidNo = bidNo;
		this.accountNo = accountNo;
		this.rate = rate;
		this.amount = amount;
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

	@Override
	public String toString() {
		return "GetContractFormDetailsResp [id=" + id + ", companyName=" + companyName + ", individual=" + individual
				+ ", contractPeriod=" + contractPeriod + ", bidNo=" + bidNo + ", accountNo=" + accountNo + ", rate="
				+ rate + ", amount=" + amount + "]";
	}

}
