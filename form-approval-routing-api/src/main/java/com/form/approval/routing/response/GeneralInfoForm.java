/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GeneralInfoForm {
	
	 private long formNo;
	    private long formId;
	    private String formTitle;
	    private String rationale;
	    private String recommendation;
	    private long routeId;
	    private long organisedBy;
	    private int locationId;
	    private String resolutionType;
	    private String accountNo;
	    private long initiatedBy;
	    private String initiatedByName;
	    private String initiatedOn;
	    private long currentHolder;
	    private String formStatus;
	    private String fundStatus;
	    private String resubmittedStatus;
	    private String updatedOn;

	    public GeneralInfoForm() {
	    }

	    public GeneralInfoForm(long formNo, long formId, String formTitle, String rationale,
	                           String recommendation, long routeId, long organisedBy, int locationId,
	                           String resolutionType, String accountNo, long initiatedBy, String initiatedByName,
	                           String initiatedOn, long currentHolder, String formStatus,
	                           String fundStatus, String resubmittedStatus, String updatedOn) {
	        this.formNo = formNo;
	        this.formId = formId;
	        this.formTitle = formTitle;
	        this.rationale = rationale;
	        this.recommendation = recommendation;
	        this.routeId = routeId;
	        this.organisedBy = organisedBy;
	        this.locationId = locationId;
	        this.resolutionType = resolutionType;
	        this.accountNo = accountNo;
	        this.initiatedBy = initiatedBy;
	        this.initiatedByName = initiatedByName;
	        this.initiatedOn = initiatedOn;
	        this.currentHolder = currentHolder;
	        this.formStatus = formStatus;
	        this.fundStatus = fundStatus;
	        this.resubmittedStatus = resubmittedStatus;
	        this.updatedOn = updatedOn;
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

	    public String getFormTitle() {
	        return formTitle;
	    }

	    public void setFormTitle(String formTitle) {
	        this.formTitle = formTitle;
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

	    public long getOrganisedBy() {
	        return organisedBy;
	    }

	    public void setOrganisedBy(long organisedBy) {
	        this.organisedBy = organisedBy;
	    }

	    public int getLocationId() {
	        return locationId;
	    }

	    public void setLocationId(int locationId) {
	        this.locationId = locationId;
	    }

	    public String getResolutionType() {
	        return resolutionType;
	    }

	    public void setResolutionType(String resolutionType) {
	        this.resolutionType = resolutionType;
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
	    
	    @Override
	    public String toString() {
	        return "GeneralInfoForm [formNo=" + formNo +
	               ", formId=" + formId +
	               ", formTitle=" + formTitle +
	               ", rationale=" + rationale +
	               ", recommendation=" + recommendation +
	               ", routeId=" + routeId +
	               ", organisedBy=" + organisedBy +
	               ", locationId=" + locationId +
	               ", resolutionType=" + resolutionType +
	               ", accountNo=" + accountNo +
	               ", initiatedBy=" + initiatedBy +
	               ", initiatedByName=" + initiatedByName +
	               ", initiatedOn=" + initiatedOn +
	               ", currentHolder=" + currentHolder +
	               ", formStatus=" + formStatus +
	               ", fundStatus=" + fundStatus +
	               ", resubmittedStatus=" + resubmittedStatus +
	               ", updatedOn=" + updatedOn + "]";
	    }
}
