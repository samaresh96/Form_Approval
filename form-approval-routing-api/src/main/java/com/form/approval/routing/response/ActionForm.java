/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ActionForm {

	private long formNo;
	private long formId;
	private long routeNo;
	private String formTitle;
	private String pdfHeader;
	private String formAbbrev;
	private String formType;
	private String rationale;
	private String recommendation;
	private long routeId;
	private String routeName;
	private long organisedBy;
	private String organisedByName;
	private int locationId;
	private String locationName;
	private String resolutionType;
	private String resolutionTypeName;
	private String accountNo;
	private long initiatedBy;
	private String initiatedByName;
	private String initiatedOn;
	private long currentHolder;
	private String formStatus;
	private String formStatusName;
	private String fundStatus;
	private String fundStatusName;
	private String resubmittedStatus;
	private String updatedOn;
	private String indicator;

	private List<ContractDetail> contarctDetailList;
	private List<ExtracompDetail> extraCompDetailList;
	private List<GrantDetail> grantDetailList;
	private List<PaymentDetail> paymentDetailList;
	private List<PurchasingDetail> purchasingDetailList;
	private List<TravelDetail> travelDetailList;
	private List<FileDetails> documentList;
	private List<GetActionFormApprovalStatusResp> approvalStatusList;

	@JsonProperty("updateFormInfo")
	private boolean updateFormInfo;
	@JsonProperty("getFormInfoAfterUpdate")
	private boolean getFormInfoAfterUpdate;

	@JsonProperty("getDetailAfterUpdate")
	private boolean getDetailAfterUpdate;

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<UserResponse> userList;
	private List<UserRouteResponse> routeList;
	private List<UserFormInfoResp> formList;
	private List<Locations> locationList;
	@JsonProperty("loggedInUserID")
	private String loggedInUserId;
	private String approvedComment;

	public ActionForm() {

	}

	public ActionForm(long formNo, long formId, long routeNo, String formTitle, String pdfHeader, String formAbbrev,
			String formType, String rationale, String recommendation, long routeId, String routeName, long organisedBy,
			String organisedByName, int locationId, String locationName, String resolutionType,
			String resolutionTypeName, String accountNo, long initiatedBy, String initiatedByName, String initiatedOn,
			long currentHolder, String formStatus, String formStatusName, String fundStatus, String fundStatusName,
			String resubmittedStatus, String updatedOn, List<FileDetails> documentList,
			List<GetActionFormApprovalStatusResp> approvalStatusList, String approvedComment) {

		this.formNo = formNo;
		this.formId = formId;
		this.routeNo = routeNo;
		this.formTitle = formTitle;
		this.pdfHeader = pdfHeader;
		this.formAbbrev = formAbbrev;
		this.formType = formType;
		this.rationale = rationale;
		this.recommendation = recommendation;
		this.routeId = routeId;
		this.routeName = routeName;
		this.organisedBy = organisedBy;
		this.organisedByName = organisedByName;
		this.locationId = locationId;
		this.locationName = locationName;
		this.resolutionType = resolutionType;
		this.resolutionTypeName = resolutionTypeName;
		this.accountNo = accountNo;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.initiatedOn = initiatedOn;
		this.currentHolder = currentHolder;
		this.formStatus = formStatus;
		this.formStatusName = formStatusName;
		this.fundStatus = fundStatus;
		this.fundStatusName = fundStatusName;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
		this.documentList = documentList;
		this.approvalStatusList = approvalStatusList;
		this.approvedComment = approvedComment;
	}

	public ActionForm(long formNo, long formId, long routeNo, String formTitle, String pdfHeader, String rationale,
			String recommendation, long routeId, long organisedBy, String organisedByName, int locationId,
			String resolutionType, String accountNo, long initiatedBy, String initiatedByName, String initiatedOn,
			long currentHolder, String formStatus, String fundStatus, String fundStatusName, String resubmittedStatus,
			String updatedOn, List<ContractDetail> contarctDetailList, List<ExtracompDetail> extraCompDetailList,
			List<GrantDetail> grantDetailList, List<PaymentDetail> paymentDetailList,
			List<PurchasingDetail> purchasingDetailList, List<TravelDetail> travelDetailDetailList, boolean success,
			String message, String accessedOn, Map<?, ?> configList, List<LookupDetails> lookupList,
			List<UserResponse> userList, List<UserRouteResponse> routeList, List<UserFormInfoResp> formList,
			List<Locations> locationList) {

		this.formNo = formNo;
		this.formId = formId;
		this.routeNo = routeNo;
		this.formTitle = formTitle;
		this.pdfHeader = pdfHeader;
		this.rationale = rationale;
		this.recommendation = recommendation;
		this.routeId = routeId;
		this.organisedBy = organisedBy;
		this.organisedByName = organisedByName;
		this.locationId = locationId;
		this.resolutionType = resolutionType;
		this.accountNo = accountNo;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.initiatedOn = initiatedOn;
		this.currentHolder = currentHolder;
		this.formStatus = formStatus;
		this.fundStatus = fundStatus;
		this.fundStatusName = fundStatusName;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
		this.contarctDetailList = contarctDetailList;
		this.extraCompDetailList = extraCompDetailList;
		this.grantDetailList = grantDetailList;
		this.paymentDetailList = paymentDetailList;
		this.purchasingDetailList = purchasingDetailList;
		this.travelDetailList = travelDetailDetailList;
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.userList = userList;
		this.routeList = routeList;
		this.formList = formList;
		this.locationList = locationList;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public long getRouteNo() {
		return routeNo;
	}

	public void setRouteNo(long routeNo) {
		this.routeNo = routeNo;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public String getPdfHeader() {
		return pdfHeader;
	}

	public void setPdfHeader(String pdfHeader) {
		this.pdfHeader = pdfHeader;
	}

	/**
	 * @return the formAbbrev
	 */
	public String getFormAbbrev() {
		return formAbbrev;
	}

	/**
	 * @param formAbbrev the formAbbrev to set
	 */
	public void setFormAbbrev(String formAbbrev) {
		this.formAbbrev = formAbbrev;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getRationale() {
		return rationale;
	}

	public void setRationale(String rationale) {
		this.rationale = rationale;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	/**
	 * @return the routeName
	 */
	public String getRouteName() {
		return routeName;
	}

	/**
	 * @param routeName the routeName to set
	 */
	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public long getOrganisedBy() {
		return organisedBy;
	}

	public void setOrganisedBy(long organisedBy) {
		this.organisedBy = organisedBy;
	}

	public String getOrganisedByName() {
		return organisedByName;
	}

	public void setOrganisedByName(String organisedByName) {
		this.organisedByName = organisedByName;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	/**
	 * @return the locationName
	 */
	public String getLocationName() {
		return locationName;
	}

	/**
	 * @param locationName the locationName to set
	 */
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getResolutionType() {
		return resolutionType;
	}

	public void setResolutionType(String resolutionType) {
		this.resolutionType = resolutionType;
	}

	/**
	 * @return the resolutionTypeName
	 */
	public String getResolutionTypeName() {
		return resolutionTypeName;
	}

	/**
	 * @param resolutionTypeName the resolutionTypeName to set
	 */
	public void setResolutionTypeName(String resolutionTypeName) {
		this.resolutionTypeName = resolutionTypeName;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getInitiatedByName() {
		return initiatedByName;
	}

	public void setInitiatedByName(String initiatedByName) {
		this.initiatedByName = initiatedByName;
	}

	public String getInitiatedOn() {
		return initiatedOn;
	}

	public void setInitiatedOn(String initiatedOn) {
		this.initiatedOn = initiatedOn;
	}

	public long getCurrentHolder() {
		return currentHolder;
	}

	public void setCurrentHolder(long currentHolder) {
		this.currentHolder = currentHolder;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	/**
	 * @return the formStatusName
	 */
	public String getFormStatusName() {
		return formStatusName;
	}

	/**
	 * @param formStatusName the formStatusName to set
	 */
	public void setFormStatusName(String formStatusName) {
		this.formStatusName = formStatusName;
	}

	public String getFundStatus() {
		return fundStatus;
	}

	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	public String getResubmittedStatus() {
		return resubmittedStatus;
	}

	public void setResubmittedStatus(String resubmittedStatus) {
		this.resubmittedStatus = resubmittedStatus;
	}

	public String getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public List<ContractDetail> getContarctDetailList() {
		return contarctDetailList;
	}

	public void setContarctDetailList(List<ContractDetail> contarctDetailList) {
		this.contarctDetailList = contarctDetailList;
	}

	public List<ExtracompDetail> getExtraCompDetailList() {
		return extraCompDetailList;
	}

	public void setExtraCompDetailList(List<ExtracompDetail> extraCompDetailList) {
		this.extraCompDetailList = extraCompDetailList;
	}

	public List<GrantDetail> getGrantDetailList() {
		return grantDetailList;
	}

	public void setGrantDetailList(List<GrantDetail> grantDetailList) {
		this.grantDetailList = grantDetailList;
	}

	public List<PaymentDetail> getPaymentDetailList() {
		return paymentDetailList;
	}

	public void setPaymentDetailList(List<PaymentDetail> paymentDetailList) {
		this.paymentDetailList = paymentDetailList;
	}

	public List<PurchasingDetail> getPurchasingDetailList() {
		return purchasingDetailList;
	}

	public void setPurchasingDetailList(List<PurchasingDetail> purchasingDetailList) {
		this.purchasingDetailList = purchasingDetailList;
	}

	public List<TravelDetail> getTravelDetailList() {
		return travelDetailList;
	}

	public void setTravelDetailList(List<TravelDetail> travelDetailList) {
		this.travelDetailList = travelDetailList;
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

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	public List<UserFormInfoResp> getFormList() {
		return formList;
	}

	public void setFormList(List<UserFormInfoResp> formList) {
		this.formList = formList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public boolean isUpdateFormInfo() {
		return updateFormInfo;
	}

	public void setUpdateFormInfo(boolean updateFormInfo) {
		this.updateFormInfo = updateFormInfo;
	}

	public boolean isGetFormInfoAfterUpdate() {
		return getFormInfoAfterUpdate;
	}

	public void setGetFormInfoAfterUpdate(boolean getFormInfoAfterUpdate) {
		this.getFormInfoAfterUpdate = getFormInfoAfterUpdate;
	}

	public boolean isGetDetailAfterUpdate() {
		return getDetailAfterUpdate;
	}

	public void setGetDetailAfterUpdate(boolean getDetailAfterUpdate) {
		this.getDetailAfterUpdate = getDetailAfterUpdate;
	}

	public List<FileDetails> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<FileDetails> documentList) {
		this.documentList = documentList;
	}

	public List<GetActionFormApprovalStatusResp> getApprovalStatusList() {
		return approvalStatusList;
	}

	public void setApprovalStatusList(List<GetActionFormApprovalStatusResp> approvalStatusList) {
		this.approvalStatusList = approvalStatusList;
	}

	public String getFundStatusName() {
		return fundStatusName;
	}

	public void setFundStatusName(String fundStatusName) {
		this.fundStatusName = fundStatusName;
	}

	public String getApprovedComment() {
		return approvedComment;
	}

	public void setApprovedComment(String approvedComment) {
		this.approvedComment = approvedComment;
	}

	@Override
	public String toString() {
		return "ActionForm [formNo=" + formNo + ", formId=" + formId + ", routeNo=" + routeNo + ", formTitle="
				+ formTitle + ", pdfHeader=" + pdfHeader + ", formAbbrev=" + formAbbrev + ", formType=" + formType
				+ ", rationale=" + rationale + ", recommendation=" + recommendation + ", routeId=" + routeId
				+ ", routeName=" + routeName + ", organisedBy=" + organisedBy + ", organisedByName=" + organisedByName
				+ ", locationId=" + locationId + ", locationName=" + locationName + ", resolutionType=" + resolutionType
				+ ", resolutionTypeName=" + resolutionTypeName + ", accountNo=" + accountNo + ", initiatedBy="
				+ initiatedBy + ", initiatedByName=" + initiatedByName + ", initiatedOn=" + initiatedOn
				+ ", currentHolder=" + currentHolder + ", formStatus=" + formStatus + ", formStatusName="
				+ formStatusName + ", fundStatus=" + fundStatus + ", fundStatusName=" + fundStatusName
				+ ", resubmittedStatus=" + resubmittedStatus + ", updatedOn=" + updatedOn + ", indicator=" + indicator
				+ ", contarctDetailList=" + contarctDetailList + ", extraCompDetailList=" + extraCompDetailList
				+ ", grantDetailList=" + grantDetailList + ", paymentDetailList=" + paymentDetailList
				+ ", purchasingDetailList=" + purchasingDetailList + ", travelDetailList=" + travelDetailList
				+ ", documentList=" + documentList + ", approvalStatusList=" + approvalStatusList + ", updateFormInfo="
				+ updateFormInfo + ", getFormInfoAfterUpdate=" + getFormInfoAfterUpdate + ", getDetailAfterUpdate="
				+ getDetailAfterUpdate + ", success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", userList=" + userList
				+ ", routeList=" + routeList + ", formList=" + formList + ", locationList=" + locationList
				+ ", loggedInUserId=" + loggedInUserId + ",approvedComment=" + approvedComment + "]";
	}

}
