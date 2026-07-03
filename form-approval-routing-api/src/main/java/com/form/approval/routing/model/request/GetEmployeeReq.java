/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetEmployeeReq {
	private String search;

	public GetEmployeeReq() {
	}

	public GetEmployeeReq(String search) {

		this.search = search;
	}

	/**
	 * @return the search
	 */
	public String getSearch() {
		return search;
	}

	/**
	 * @param search the search to set
	 */
	public void setSearch(String search) {
		this.search = search;
	}

	@Override
	public String toString() {
		return "GetEmployeeReq [search=" + search + "]";
	}

}
