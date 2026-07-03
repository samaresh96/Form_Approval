/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GenerateCodeRequest {
	private long id;
	private String name;
	private String email;
	private String registrationCode;
	private String status;
	private String indicator;

	public GenerateCodeRequest() {

	}

	public GenerateCodeRequest(long id, String name, String email, String registrationCode, String status,
			String indicator) {

		this.id = id;
		this.name = name;
		this.email = email;
		this.registrationCode = registrationCode;
		this.status = status;
		this.indicator = indicator;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRegistrationCode() {
		return registrationCode;
	}

	public void setRegistrationCode(String registrationCode) {
		this.registrationCode = registrationCode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "GenerateCodeRequest [id=" + id + ", name=" + name + ", email=" + email + ", registrationCode="
				+ registrationCode + ", status=" + status + ", indicator=" + indicator + "]";
	}

}
