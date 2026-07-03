/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GenerateRegistrationResp {

	long id;

	public GenerateRegistrationResp() {

	}

	public GenerateRegistrationResp(long id) {

		this.id = id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "GenerateRegistrationResp [id=" + id + "]";
	}

}
