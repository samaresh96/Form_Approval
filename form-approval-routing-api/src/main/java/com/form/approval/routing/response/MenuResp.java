/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MenuResp {
	private String menuShortName;
	private String navigationPath;
	private String menuName;
	@JsonProperty("isPrivilege")
	private boolean privilege;
	@JsonProperty("isRoutedActionForm")
	private boolean routedActionForm;
	@JsonProperty("isGenerateReport")
	private boolean generateReport;
	@JsonProperty("isBudgetTransfer")
	private boolean budgetTransfer;

	@JsonProperty("isReceivedEmail")
	private boolean receivedEmail;
	private long id;
	private String type;
	private String urlPath;

	public MenuResp() {
	}

	public MenuResp(String menuShortName, String navigationPath, String menuName, boolean privilege,
			boolean routedActionForm, boolean generateReport, boolean budgetTransfer, boolean receivedEmail, long id,
			String type, String urlPath) {

		this.menuShortName = menuShortName;
		this.navigationPath = navigationPath;
		this.menuName = menuName;
		this.privilege = privilege;
		this.routedActionForm = routedActionForm;
		this.generateReport = generateReport;
		this.budgetTransfer = budgetTransfer;
		this.receivedEmail = receivedEmail;
		this.id = id;
		this.type = type;
		this.urlPath = urlPath;
	}

	public String getMenuShortName() {
		return menuShortName;
	}

	public void setMenuShortName(String menuShortName) {
		this.menuShortName = menuShortName;
	}

	public String getNavigationPath() {
		return navigationPath;
	}

	public void setNavigationPath(String navigationPath) {
		this.navigationPath = navigationPath;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public boolean isPrivilege() {
		return privilege;
	}

	public void setPrivilege(boolean privilege) {
		this.privilege = privilege;
	}

	public boolean isRoutedActionForm() {
		return routedActionForm;
	}

	public void setRoutedActionForm(boolean routedActionForm) {
		this.routedActionForm = routedActionForm;
	}

	public boolean isGenerateReport() {
		return generateReport;
	}

	public void setGenerateReport(boolean generateReport) {
		this.generateReport = generateReport;
	}

	public boolean isBudgetTransfer() {
		return budgetTransfer;
	}

	public void setBudgetTransfer(boolean budgetTransfer) {
		this.budgetTransfer = budgetTransfer;
	}

	public boolean isReceivedEmail() {
		return receivedEmail;
	}

	public void setReceivedEmail(boolean receivedEmail) {
		this.receivedEmail = receivedEmail;
	}

	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getUrlPath() {
		return urlPath;
	}

	public void setUrlPath(String urlPath) {
		this.urlPath = urlPath;
	}

	@Override
	public String toString() {
		return "MenuResp [menuShortName=" + menuShortName + ", navigationPath=" + navigationPath + ", menuName="
				+ menuName + ", privilege=" + privilege + ", routedActionForm=" + routedActionForm + ", generateReport="
				+ generateReport + ", budgetTransfer=" + budgetTransfer + ", receivedEmail=" + receivedEmail + ", id="
				+ id + ", type=" + type + ", urlPath=" + urlPath + "]";
	}

}
