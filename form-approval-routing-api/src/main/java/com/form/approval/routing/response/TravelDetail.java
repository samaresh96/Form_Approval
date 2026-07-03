/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TravelDetail {
	private long id;
	private long formNo;
	private String account;
	private String empName;
	@JsonProperty("empID")
	private String empId;
	private String travelTo;
	@JsonProperty("travelFromDate")
	private String travelFromDate;
	@JsonProperty("travelToDate")
	private String travelToDate;
	@JsonProperty("noOfDays")
	private int noOfDays;
	private String food;
	private String milage;
	private String hotel;
	private String amount;
	private String title;
	private String indicator;

	public TravelDetail() {

	}

	public TravelDetail(long id, long formNo, String account, String empName, String empId, String travelTo,
			String travelFromDate, String travelToDate, int noOfDays, String food, String milage, String hotel,
			String amount, String title) {

		this.id = id;
		this.formNo = formNo;
		this.account = account;
		this.empName = empName;
		this.empId = empId;
		this.travelTo = travelTo;
		this.travelFromDate = travelFromDate;
		this.travelToDate = travelToDate;
		this.noOfDays = noOfDays;
		this.food = food;
		this.milage = milage;
		this.hotel = hotel;
		this.amount = amount;
		this.title = title;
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

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getTravelTo() {
		return travelTo;
	}

	public void setTravelTo(String travelTo) {
		this.travelTo = travelTo;
	}

	public String getTravelFromDate() {
		return travelFromDate;
	}

	public void setTravelFromDate(String travelFromDate) {
		this.travelFromDate = travelFromDate;
	}

	public String getTravelToDate() {
		return travelToDate;
	}

	public void setTravelToDate(String travelToDate) {
		this.travelToDate = travelToDate;
	}

	public int getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(int noOfDays) {
		this.noOfDays = noOfDays;
	}

	public String getFood() {
		return food;
	}

	public void setFood(String food) {
		this.food = food;
	}

	public String getMilage() {
		return milage;
	}

	public void setMilage(String milage) {
		this.milage = milage;
	}

	public String getHotel() {
		return hotel;
	}

	public void setHotel(String hotel) {
		this.hotel = hotel;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getTitle() {
		return title;
	}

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
		return "TravelDetail [id=" + id + ", formNo=" + formNo + ", account=" + account + ", empName=" + empName
				+ ", empId=" + empId + ", travelTo=" + travelTo + ", travelFromDate=" + travelFromDate
				+ ", travelToDate=" + travelToDate + ", noOfDays=" + noOfDays + ", food=" + food + ", milage=" + milage
				+ ", hotel=" + hotel + ", amount=" + amount + ", title=" + title + ", indicator=" + indicator + "]";
	}

}
