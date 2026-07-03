/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class FormVsUserResp {

	private Long id;
	private String userId;
	private Long employeeId;
	private String name;
	private String email;
	private int locationId;
	private String userType;
	private boolean active;
	private String formType;

	public FormVsUserResp() {
	}

	public FormVsUserResp(Long id, String userId, Long employeeId, String name, String email, int locationId,
			String userType, boolean active, String formType) {
		this.id = id;
		this.userId = userId;
		this.employeeId = employeeId;
		this.name = name;
		this.email = email;
		this.locationId = locationId;
		this.userType = userType;
		this.active = active;
		this.formType = formType;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	@Override
	public String toString() {
		return "FormVsUserResp [id=" + id + ", userId=" + userId + ", employeeId=" + employeeId + ", name=" + name
				+ ", email=" + email + ", locationId=" + locationId + ", userType=" + userType + ", active=" + active
				+ ", formType=" + formType + "]";
	}

}
