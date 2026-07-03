/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserInfoUpdatePasswordResp {

	private long tagId;
	private String verifiedOn;

	public UserInfoUpdatePasswordResp() {
	}

	public UserInfoUpdatePasswordResp(long tagId, String verifiedOn) {
		this.tagId = tagId;
		this.verifiedOn = verifiedOn;
	}

	public long getTagId() {
		return tagId;
	}

	public void setTagId(long tagId) {
		this.tagId = tagId;
	}

	public String getVerifiedOn() {
		return verifiedOn;
	}

	public void setVerifiedOn(String verifiedOn) {
		this.verifiedOn = verifiedOn;
	}

	@Override
	public String toString() {
		return "UserInfoUpdatePasswordResp [tagId=" + tagId + ", verifiedOn=" + verifiedOn + "]";
	}

}
