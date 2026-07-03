/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class AssignInfoForm {
	private long id;
	private String userId;
	private String userName;
	private String formType;
	private String eFormType;

	public AssignInfoForm() {

	}

	public AssignInfoForm(long id, String userId, String userName, String formType, String eFormType) {

		this.id = id;
		this.userId = userId;
		this.userName = userName;
		this.formType = formType;
		this.eFormType = eFormType;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String geteFormType() {
		return eFormType;
	}

	public void seteFormType(String eFormType) {
		this.eFormType = eFormType;
	}

	@Override
	public String toString() {
		return "AssignInfoForm [id=" + id + ", userId=" + userId + ", userName=" + userName + ", formType=" + formType
				+ ", eFormType=" + eFormType + "]";
	}

}
