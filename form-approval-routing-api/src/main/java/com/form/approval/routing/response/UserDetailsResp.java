/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserDetailsResp {
	private String name;
	private String code;
	private String date;
	private String time;
	private String emailId;
	private String phone;
	private String address;

	private String street;
	private String houseNo;
	private String state;
	private String city;
	private String zip;
	private String country;

	private String request;
	private String months;
	private String year;

	private boolean convicted;
	private boolean comPurpose;
	private boolean legalProce;

	private String initials;

	public UserDetailsResp() {

	}

	public UserDetailsResp(String name, String code, String date, String time, String emailId, String phone,
			String address, String street, String houseNo, String state, String city, String zip, String country,
			String request, String months, String year, boolean convicted, boolean comPurpose, boolean legalProce,
			String initials) {

		this.name = name;
		this.code = code;
		this.date = date;
		this.time = time;
		this.emailId = emailId;
		this.phone = phone;
		this.address = address;
		this.street = street;
		this.houseNo = houseNo;
		this.state = state;
		this.city = city;
		this.zip = zip;
		this.country = country;
		this.request = request;
		this.months = months;
		this.year = year;
		this.convicted = convicted;
		this.comPurpose = comPurpose;
		this.legalProce = legalProce;
		this.initials = initials;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRequest() {
		return request;
	}

	public void setRequest(String request) {
		this.request = request;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getMonths() {
		return months;
	}

	public void setMonths(String months) {
		this.months = months;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getHouseNo() {
		return houseNo;
	}

	public void setHouseNo(String houseNo) {
		this.houseNo = houseNo;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public boolean isConvicted() {
		return convicted;
	}

	public void setConvicted(boolean convicted) {
		this.convicted = convicted;
	}

	public boolean isComPurpose() {
		return comPurpose;
	}

	public void setComPurpose(boolean comPurpose) {
		this.comPurpose = comPurpose;
	}

	public boolean isLegalProce() {
		return legalProce;
	}

	public void setLegalProce(boolean legalProce) {
		this.legalProce = legalProce;
	}

	public String getInitials() {
		return initials;
	}

	public void setInitials(String initials) {
		this.initials = initials;
	}

	@Override
	public String toString() {
		return "UserDetailsResp [name=" + name + ", code=" + code + ", date=" + date + ", time=" + time + ", emailId="
				+ emailId + ", phone=" + phone + ", address=" + address + ", street=" + street + ", houseNo=" + houseNo
				+ ", state=" + state + ", city=" + city + ", zip=" + zip + ", country=" + country + ", request="
				+ request + ", months=" + months + ", year=" + year + ", convicted=" + convicted + ", comPurpose="
				+ comPurpose + ", legalProce=" + legalProce + ", initials=" + initials + "]";
	}

}
