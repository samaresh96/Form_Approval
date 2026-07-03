/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class RouteDetailsXmlString {
	private long routeDetailId;
	private int rank;
	private long approverId;
	private String description;
	private String indicator;

	public RouteDetailsXmlString() {

	}

	public RouteDetailsXmlString(long routeDetailId, int rank, long approverId, String description, String indicator) {

		this.routeDetailId = routeDetailId;
		this.rank = rank;
		this.approverId = approverId;
		this.description = description;
		this.indicator = indicator;
	}

	/**
	 * @return the routeDetailId
	 */
	public long getRouteDetailId() {
		return routeDetailId;
	}

	/**
	 * @param routeDetailId the routeDetailId to set
	 */
	public void setRouteDetailId(long routeDetailId) {
		this.routeDetailId = routeDetailId;
	}

	/**
	 * @return the rank
	 */
	public int getRank() {
		return rank;
	}

	/**
	 * @param rank the rank to set
	 */
	public void setRank(int rank) {
		this.rank = rank;
	}

	/**
	 * @return the approverId
	 */
	public long getApproverId() {
		return approverId;
	}

	/**
	 * @param approverId the approverId to set
	 */
	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the indicator
	 */
	public String getIndicator() {
		return indicator;
	}

	/**
	 * @param indicator the indicator to set
	 */
	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "RouteDetailsXmlString [routeDetailId=" + routeDetailId + ", rank=" + rank + ", approverId=" + approverId
				+ ", description=" + description + ", indicator=" + indicator + "]";
	}

}
