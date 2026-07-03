/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class AFCommentDataResp {
	private long id;
	private long formNo;
	private long routingId;
	private String appvComment;
	private long commentedBy;
	private String commentedByName;
	private String commentedOn;

	public AFCommentDataResp() {
	}

	public AFCommentDataResp(long id, long formNo, long routingId, String appvComment, long commentedBy,
			String commentedByName, String commentedOn) {
		this.id = id;
		this.formNo = formNo;
		this.routingId = routingId;
		this.appvComment = appvComment;
		this.commentedBy = commentedBy;
		this.commentedByName = commentedByName;
		this.commentedOn = commentedOn;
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

	public long getRoutingId() {
		return routingId;
	}

	public void setRoutingId(long routingId) {
		this.routingId = routingId;
	}

	public String getAppvComment() {
		return appvComment;
	}

	public void setAppvComment(String appvComment) {
		this.appvComment = appvComment;
	}

	public long getCommentedBy() {
		return commentedBy;
	}

	public void setCommentedBy(long commentedBy) {
		this.commentedBy = commentedBy;
	}

	public String getCommentedByName() {
		return commentedByName;
	}

	public void setCommentedByName(String commentedByName) {
		this.commentedByName = commentedByName;
	}

	public String getCommentedOn() {
		return commentedOn;
	}

	public void setCommentedOn(String commentedOn) {
		this.commentedOn = commentedOn;
	}

	@Override
	public String toString() {
		return "AFCommentDataResp [id=" + id + ", formNo=" + formNo + ", routingId=" + routingId + ", appvComment="
				+ appvComment + ", commentedBy=" + commentedBy + ", commentedByName=" + commentedByName
				+ ", commentedOn=" + commentedOn + "]";
	}

}
