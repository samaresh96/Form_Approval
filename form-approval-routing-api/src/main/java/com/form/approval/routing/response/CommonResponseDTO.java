/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "isSuccess", "message", "accessedOn", "records" })
/**
 * 
 * 
 * Date: 03-June-2025 Class: CommonResponseDTO.java Purpose:model class use for
 * various purpose
 *
 */
public class CommonResponseDTO {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<?> records;
	@JsonProperty("isValidCode")
	private boolean validCode;
	private long count;
	private List<UserResponse> userList;
	private List<LookupDetails> lookupList;
	private List<MenuResp> menuList;
	private List<UserFormInfoResp> formList;
	private long activeUserCount;

	public CommonResponseDTO() {
	}

	public CommonResponseDTO(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<?> records) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.records = records;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	public List<?> getRecords() {
		return records;
	}

	public void setRecords(List<?> records) {
		this.records = records;
	}

	public boolean isValidCode() {
		return validCode;
	}

	public void setValidCode(boolean validCode) {
		this.validCode = validCode;
	}

	public long getCount() {
		return count;
	}

	public void setCount(long count) {
		this.count = count;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<MenuResp> getMenuList() {
		return menuList;
	}

	public void setMenuList(List<MenuResp> menuList) {
		this.menuList = menuList;
	}

	public List<UserFormInfoResp> getFormList() {
		return formList;
	}

	public void setFormList(List<UserFormInfoResp> formList) {
		this.formList = formList;
	}

	public long getActiveUserCount() {
		return activeUserCount;
	}

	public void setActiveUserCount(long activeUserCount) {
		this.activeUserCount = activeUserCount;
	}

	@Override
	public String toString() {
		return "CommonResponseDTO [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", records=" + records + ", validCode=" + validCode + ", count="
				+ count + ", userList=" + userList + ", lookupList=" + lookupList + ", menuList=" + menuList
				+ ", formList=" + formList + ", activeUserCount=" + activeUserCount + "]";
	}

}
