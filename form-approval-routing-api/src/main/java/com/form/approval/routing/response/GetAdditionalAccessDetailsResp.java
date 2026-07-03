/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetAdditionalAccessDetailsResp {
	private long id;
	private String accessType;
	private String accessTypeName;

	public GetAdditionalAccessDetailsResp() {
	}

	public GetAdditionalAccessDetailsResp(long id, String accessType, String accessTypeName) {
		this.id = id;
		this.accessType = accessType;
		this.accessTypeName = accessTypeName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAccessType() {
		return accessType;
	}

	public void setAccessType(String accessType) {
		this.accessType = accessType;
	}

	public String getAccessTypeName() {
		return accessTypeName;
	}

	public void setAccessTypeName(String accessTypeName) {
		this.accessTypeName = accessTypeName;
	}

	@Override
	public String toString() {
		return "GetAdditionalAccessDetailsResp [id=" + id + ", accessType=" + accessType + ", accessTypeName="
				+ accessTypeName + "]";
	}

}
