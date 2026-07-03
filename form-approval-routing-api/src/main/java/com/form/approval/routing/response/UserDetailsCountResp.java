/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserDetailsCountResp {

	private Long count;
	private Long activeUserCount;

	public UserDetailsCountResp(Long count, Long activeUserCount) {
		this.count = count;
		this.activeUserCount = activeUserCount;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	public Long getActiveUserCount() {
		return activeUserCount;
	}

	public void setActiveUserCount(Long activeUserCount) {
		this.activeUserCount = activeUserCount;
	}

	@Override
	public String toString() {
		return "UserDetailsCountResp [count=" + count + ", activeUserCount=" + activeUserCount + "]";
	}

}
