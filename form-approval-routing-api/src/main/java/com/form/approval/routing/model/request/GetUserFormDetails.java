/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetUserFormDetails {
	private long id;
	private String userId;
	private int pageSize;
	private int pageNo;
	private String configKeys;
	private String lookupTypes;
	private String userTypes;
	private String userName;

	public GetUserFormDetails() {
	}

	public GetUserFormDetails(long id, String userId, int pageSize, int pageNo, String configKeys, String lookupTypes,
			String userTypes, String userName) {

		this.id = id;
		this.userId = userId;
		this.pageSize = pageSize;
		this.pageNo = pageNo;
		this.configKeys = configKeys;
		this.lookupTypes = lookupTypes;
		this.userTypes = userTypes;
		this.userName = userName;
	}

	public String getLookupTypes() {
		return lookupTypes;
	}

	public void setLookupTypes(String lookupTypes) {
		this.lookupTypes = lookupTypes;
	}

	public String getUserTypes() {
		return userTypes;
	}

	public void setUserTypes(String userTypes) {
		this.userTypes = userTypes;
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

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getPageNo() {
		return pageNo;
	}

	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Override
	public String toString() {
		return "GetUserFormDetails [id=" + id + ", userId=" + userId + ", pageSize=" + pageSize + ", pageNo=" + pageNo
				+ ", configKeys=" + configKeys + ", lookupTypes=" + lookupTypes + ", userTypes=" + userTypes
				+ ", userName=" + userName + "]";
	}

}
