/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UpdateTravelDetailsReq {
	private long travelId;
	private String account;
	private String employeeName;
	private String employeeId;
	private String travelTo;
	private String fromDate;
	private String toDate;
	private long noOfDays;
	private double food;
	private double milage;
	private double hotel;
	private double amount;
	private String title;
	private String indicator;

	public UpdateTravelDetailsReq() {

	}

	public UpdateTravelDetailsReq(long travelId, String account, String employeeName, String employeeId,
			String travelTo, String fromDate, String toDate, long noOfDays, double food, double milage, double hotel,
			double amount, String title, String indicator) {

		this.travelId = travelId;
		this.account = account;
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.travelTo = travelTo;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.noOfDays = noOfDays;
		this.food = food;
		this.milage = milage;
		this.hotel = hotel;
		this.amount = amount;
		this.title = title;
		this.indicator = indicator;
	}

	public long getTravelId() {
		return travelId;
	}

	public void setTravelId(long travelId) {
		this.travelId = travelId;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getTravelTo() {
		return travelTo;
	}

	public void setTravelTo(String travelTo) {
		this.travelTo = travelTo;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public long getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(long noOfDays) {
		this.noOfDays = noOfDays;
	}

	public double getFood() {
		return food;
	}

	public void setFood(double food) {
		this.food = food;
	}

	public double getMilage() {
		return milage;
	}

	public void setMilage(double milage) {
		this.milage = milage;
	}

	public double getHotel() {
		return hotel;
	}

	public void setHotel(double hotel) {
		this.hotel = hotel;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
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

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "UpdateTravelDetailsReq [travelId=" + travelId + ", account=" + account + ", employeeName="
				+ employeeName + ", employeeId=" + employeeId + ", travelTo=" + travelTo + ", fromDate=" + fromDate
				+ ", toDate=" + toDate + ", noOfDays=" + noOfDays + ", food=" + food + ", milage=" + milage + ", hotel="
				+ hotel + ", amount=" + amount + ", title=" + title + ", indicator=" + indicator + "]";
	}

}
