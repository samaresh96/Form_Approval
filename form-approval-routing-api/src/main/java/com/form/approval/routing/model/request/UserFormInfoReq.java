/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UserFormInfoReq {
	private long id;
	private String userType;
	private String lookupTypes;
	private String configKeys;
	private String formInfoType;
	private String userId;
	private int pagesize;
	private int pageNumber;
	private String userName;

	public UserFormInfoReq() {

	}

	public UserFormInfoReq(long id, String userType, String lookupTypes, String configKeys, String formType,
			String userName) {
		this.id = id;
		this.userType = userType;
		this.lookupTypes = lookupTypes;
		this.configKeys = configKeys;
		this.formInfoType = formType;
		this.userName = userName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getLookupTypes() {
		return lookupTypes;
	}

	public void setLookupTypes(String lookupTypes) {
		this.lookupTypes = lookupTypes;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getFormInfoType() {
		return formInfoType;
	}

	public void setFormInfoType(String formInfoType) {
		this.formInfoType = formInfoType;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public int getPagesize() {
		return pagesize;
	}

	public void setPagesize(int pagesize) {
		this.pagesize = pagesize;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Override
	public String toString() {
		return "UserFormInfoReq [id=" + id + ", userType=" + userType + ", lookupTypes=" + lookupTypes + ", configKeys="
				+ configKeys + ", formInfoType=" + formInfoType + ", userId=" + userId + ", pagesize=" + pagesize
				+ ", pageNumber=" + pageNumber + ", userName=" + userName + "]";
	}

}
