/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 
 * 
 * Date: 09-Dec-2022 Class: MailSendData.java Purpose:Use only for sending mail
 * from common utility service
 *
 */
public class MailSendData implements Serializable {

	private static final long serialVersionUID = 5634145203796208500L;

	private String emailHost;
	private String emailPort;
	private String senderEmail;
	private String senderMailPassword;
	private String[] toMail;
	private String[] bccMail;
	private String[] ccMail;
	private String mailSubject;
	private List<Map<String, String>> replacers;
	private String emailTemplatePath;
	private String authenticationRequired;
	@JsonProperty("isMailWithAttachments")
	private boolean mailWithAttachments;
	private List<File> allattachments;
	private String formText;
	@JsonProperty("isEmailPoolStsUpdate")
	private boolean EmailPoolStsUpdate; // NOSONAR

	public MailSendData() {
	}

	public MailSendData(String emailHost, String emailPort, String senderEmail, String senderMailPassword,
			String[] toMail, String[] bccMail, String[] ccMail, String mailSubject, List<Map<String, String>> replacers,
			String emailTemplatePath, String authenticationRequired, boolean mailWithAttachments,
			List<File> allattachments) {
		this.emailHost = emailHost;
		this.emailPort = emailPort;
		this.senderEmail = senderEmail;
		this.senderMailPassword = senderMailPassword;
		this.toMail = toMail;
		this.bccMail = bccMail;
		this.ccMail = ccMail;
		this.mailSubject = mailSubject;
		this.replacers = replacers;
		this.emailTemplatePath = emailTemplatePath;
		this.authenticationRequired = authenticationRequired;
		this.mailWithAttachments = mailWithAttachments;
		this.allattachments = allattachments;
	}

	public String getEmailHost() {
		return emailHost;
	}

	public void setEmailHost(String emailHost) {
		this.emailHost = emailHost;
	}

	public String getEmailPort() {
		return emailPort;
	}

	public void setEmailPort(String emailPort) {
		this.emailPort = emailPort;
	}

	public String getSenderEmail() {
		return senderEmail;
	}

	public void setSenderEmail(String senderEmail) {
		this.senderEmail = senderEmail;
	}

	public String getSenderMailPassword() {
		return senderMailPassword;
	}

	public void setSenderMailPassword(String senderMailPassword) {
		this.senderMailPassword = senderMailPassword;
	}

	public String[] getToMail() {
		return toMail;
	}

	public void setToMail(String[] toMail) {
		this.toMail = toMail;
	}

	public String[] getBccMail() {
		return bccMail;
	}

	public void setBccMail(String[] bccMail) {
		this.bccMail = bccMail;
	}

	public String[] getCcMail() {
		return ccMail;
	}

	public String getMailSubject() {
		return mailSubject;
	}

	public void setMailSubject(String mailSubject) {
		this.mailSubject = mailSubject;
	}

	public List<Map<String, String>> getReplacers() {
		return replacers;
	}

	public void setReplacers(List<Map<String, String>> replacers) {
		this.replacers = replacers;
	}

	public String getEmailTemplatePath() {
		return emailTemplatePath;
	}

	public void setEmailTemplatePath(String emailTemplatePath) {
		this.emailTemplatePath = emailTemplatePath;
	}

	public String getAuthenticationRequired() {
		return authenticationRequired;
	}

	public void setAuthenticationRequired(String authenticationRequired) {
		this.authenticationRequired = authenticationRequired;
	}

	public void setCcMail(String[] ccMail) {
		this.ccMail = ccMail;
	}

	public boolean isMailWithAttachments() {
		return mailWithAttachments;
	}

	public void setMailWithAttachments(boolean mailWithAttachments) {
		this.mailWithAttachments = mailWithAttachments;
	}

	public List<File> getAllattachments() {
		return allattachments;
	}

	public void setAllattachments(List<File> allattachments) {
		this.allattachments = allattachments;
	}

	public String getFormText() {
		return formText;
	}

	public void setFormText(String formText) {
		this.formText = formText;
	}

	public boolean isEmailPoolStsUpdate() {
		return EmailPoolStsUpdate;
	}

	public void setEmailPoolStsUpdate(boolean emailPoolStsUpdate) {
		EmailPoolStsUpdate = emailPoolStsUpdate;
	}

	@Override
	public String toString() {
		return "MailSendData [emailHost=" + emailHost + ", emailPort=" + emailPort + ", senderEmail=" + senderEmail
				+ ", senderMailPassword=" + senderMailPassword + ", toMail=" + Arrays.toString(toMail) + ", bccMail="
				+ Arrays.toString(bccMail) + ", ccMail=" + Arrays.toString(ccMail) + ", mailSubject=" + mailSubject
				+ ", replacers=" + replacers + ", emailTemplatePath=" + emailTemplatePath + ", authenticationRequired="
				+ authenticationRequired + ", mailWithAttachments=" + mailWithAttachments + ", allattachments="
				+ allattachments + ", formText=" + formText + ", EmailPoolStsUpdate=" + EmailPoolStsUpdate + "]";
	}

}
