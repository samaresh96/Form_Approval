/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.exception;

/*
 * 
 * Date: 03-June-2025
 * Class: PreApprovalException.java
 * Purpose: Pre Approval Exception exception throws from all over the application.
 *
 */
public class FormApprovalException extends RuntimeException {

	public FormApprovalException(final String errorMessage, final String errorCode) {
		super(errorMessage);
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	public FormApprovalException(final String errorMessage, final String errorCode, final Throwable throwable) {
		super(errorMessage, throwable);
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	private static final long serialVersionUID = 98798237498231L;
	private final String errorCode;
	private final String errorMessage;

	@Override
	public String toString() {
		return "TimeMgmtException [errorCode=" + errorCode + ", errorMessage=" + errorMessage + "]";
	}

}
