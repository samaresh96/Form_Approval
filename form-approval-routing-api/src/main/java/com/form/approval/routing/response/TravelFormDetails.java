/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class TravelFormDetails {
	private long id;
	private long formNo;
	private String account;
	private String empName;
	private String empId;
	private String travelYo;
	private String travelFromDate;
	private String travelToDate;
	private int noOfDays;
	private double food;
	private double milage;
	private double hotel;
	private double amount;
	private String title;

	public TravelFormDetails() {

	}

	public TravelFormDetails(long id, long formNo, String account, String empName, String empId, String travelYo,
			String travelFromDate, String travelToDate, int noOfDays, double food, double milage, double hotel,
			double amount, String title) {
		super();
		this.id = id;
		this.formNo = formNo;
		this.account = account;
		this.empName = empName;
		this.empId = empId;
		this.travelYo = travelYo;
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

	public String getTravelYo() {
		return travelYo;
	}

	public void setTravelYo(String travelYo) {
		this.travelYo = travelYo;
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

	@Override
	public String toString() {
		return "TravelFormDetails [id=" + id + ", formNo=" + formNo + ", account=" + account + ", empName=" + empName
				+ ", empId=" + empId + ", travelYo=" + travelYo + ", travelFromDate=" + travelFromDate
				+ ", travelToDate=" + travelToDate + ", noOfDays=" + noOfDays + ", food=" + food + ", milage=" + milage
				+ ", hotel=" + hotel + ", amount=" + amount + ", title=" + title + "]";
	}

}
