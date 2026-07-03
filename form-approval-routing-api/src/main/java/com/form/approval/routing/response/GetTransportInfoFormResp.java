/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetTransportInfoFormResp {

	private long formNo;
	private long formId;
	private long routeNo;
	private String tripType;
	private String tripTypeName;
	private String tfType;
	private String formAbbrev;
	private String formType;
	private String formTitle;
	private int organisation;
	private String requestorFname;
	private String requestorLname;
	private String workNo;
	private String workEmail;
	private String accountNo;
	private int studentCount;
	private int noOfBus;
	private String pickupDt;
	private String pickupTime;
	private int pickupLocation;
	private String pickupAddr;
	private String pickupCity;
	private String pickupState;
	private String pickupZip;
	private String destLocation;
	private String destAddr;
	private String destCity;
	private String destState;
	private String returnDt;
	private String returnTime;
	private String specialInfo;
	private long routeId;
	private long initiatedBy;
	private String initiatedByName;
	private String submittedDatetime;
	private long currentHolder;
	private String formStatusAbbrev;
	private String formStatus;
	private String fundStatus;
	private String resubmittedStatus;
	private String updatedOn;
	private String finalizedDatetime;
	private String previousReviewDatetime;
	private String receivedDatetime;
	private String organisationName;
	private String pickupLocationName;
	private String routeName;
	private String quoteNo;
	private String quoteDate;
	private String jobId;
	private String totalBus;
	private String driverInfo;
	private String confirmNo;
	private String contractNo;
	private double totalAmount;
	private String rejectionReason;

	public GetTransportInfoFormResp() {
	}

	public GetTransportInfoFormResp(long formNo, long formId, long routeNo, String tripType, String tripTypeName,
			String tfType, String formAbbrev, String formType, String formTitle, int organisation,
			String requestorFname, String requestorLname, String workNo, String workEmail, String accountNo,
			int studentCount, int noOfBus, String pickupDt, String pickupTime, int pickupLocation, String pickupAddr,
			String pickupCity, String pickupState, String pickupZip, String destLocation, String destAddr,
			String destCity, String destState, String returnDt, String returnTime, String specialInfo, long routeId,
			long initiatedBy, String initiatedByName, String submittedDatetime, long currentHolder,
			String formStatusAbbrev, String formStatus, String fundStatus, String resubmittedStatus, String updatedOn,
			String finalizedDatetime, String previousReviewDatetime, String receivedDatetime, String organisationName,
			String pickupLocationName, String routeName, String quoteNo, String quoteDate, String jobId,
			String totalBus, String driverInfo, String confirmNo, String contractNo, double totalAmount,
			String rejectionReason) {

		this.formNo = formNo;
		this.formId = formId;
		this.routeNo = routeNo;
		this.tripType = tripType;
		this.tripTypeName = tripTypeName;
		this.tfType = tfType;
		this.formAbbrev = formAbbrev;
		this.formType = formType;
		this.formTitle = formTitle;
		this.organisation = organisation;
		this.requestorFname = requestorFname;
		this.requestorLname = requestorLname;
		this.workNo = workNo;
		this.workEmail = workEmail;
		this.accountNo = accountNo;
		this.studentCount = studentCount;
		this.noOfBus = noOfBus;
		this.pickupDt = pickupDt;
		this.pickupTime = pickupTime;
		this.pickupLocation = pickupLocation;
		this.pickupAddr = pickupAddr;
		this.pickupCity = pickupCity;
		this.pickupState = pickupState;
		this.pickupZip = pickupZip;
		this.destLocation = destLocation;
		this.destAddr = destAddr;
		this.destCity = destCity;
		this.destState = destState;
		this.returnDt = returnDt;
		this.returnTime = returnTime;
		this.specialInfo = specialInfo;
		this.routeId = routeId;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.submittedDatetime = submittedDatetime;
		this.currentHolder = currentHolder;
		this.formStatusAbbrev = formStatusAbbrev;
		this.formStatus = formStatus;
		this.fundStatus = fundStatus;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
		this.finalizedDatetime = finalizedDatetime;
		this.previousReviewDatetime = previousReviewDatetime;
		this.receivedDatetime = receivedDatetime;
		this.organisationName = organisationName;
		this.pickupLocationName = pickupLocationName;
		this.routeName = routeName;
		this.quoteNo = quoteNo;
		this.quoteDate = quoteDate;
		this.jobId = jobId;
		this.totalBus = totalBus;
		this.driverInfo = driverInfo;
		this.confirmNo = confirmNo;
		this.contractNo = contractNo;
		this.totalAmount = totalAmount;
		this.rejectionReason = rejectionReason;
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

	public String getTripType() {
		return tripType;
	}

	public void setTripType(String tripType) {
		this.tripType = tripType;
	}

	public String getTripTypeName() {
		return tripTypeName;
	}

	public void setTripTypeName(String tripTypeName) {
		this.tripTypeName = tripTypeName;
	}

	public String getTfType() {
		return tfType;
	}

	public void setTfType(String tfType) {
		this.tfType = tfType;
	}

	public String getFormAbbrev() {
		return formAbbrev;
	}

	public void setFormAbbrev(String formAbbrev) {
		this.formAbbrev = formAbbrev;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public int getOrganisation() {
		return organisation;
	}

	public void setOrganisation(int organisation) {
		this.organisation = organisation;
	}

	public String getRequestorFname() {
		return requestorFname;
	}

	public void setRequestorFname(String requestorFname) {
		this.requestorFname = requestorFname;
	}

	public String getRequestorLname() {
		return requestorLname;
	}

	public void setRequestorLname(String requestorLname) {
		this.requestorLname = requestorLname;
	}

	public String getWorkNo() {
		return workNo;
	}

	public void setWorkNo(String workNo) {
		this.workNo = workNo;
	}

	public String getWorkEmail() {
		return workEmail;
	}

	public void setWorkEmail(String workEmail) {
		this.workEmail = workEmail;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public int getStudentCount() {
		return studentCount;
	}

	public void setStudentCount(int studentCount) {
		this.studentCount = studentCount;
	}

	public int getNoOfBus() {
		return noOfBus;
	}

	public void setNoOfBus(int noOfBus) {
		this.noOfBus = noOfBus;
	}

	public String getPickupDt() {
		return pickupDt;
	}

	public void setPickupDt(String pickupDt) {
		this.pickupDt = pickupDt;
	}

	public String getPickupTime() {
		return pickupTime;
	}

	public void setPickupTime(String pickupTime) {
		this.pickupTime = pickupTime;
	}

	public int getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(int pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getPickupAddr() {
		return pickupAddr;
	}

	public void setPickupAddr(String pickupAddr) {
		this.pickupAddr = pickupAddr;
	}

	public String getPickupCity() {
		return pickupCity;
	}

	public void setPickupCity(String pickupCity) {
		this.pickupCity = pickupCity;
	}

	public String getPickupState() {
		return pickupState;
	}

	public void setPickupState(String pickupState) {
		this.pickupState = pickupState;
	}

	public String getPickupZip() {
		return pickupZip;
	}

	public void setPickupZip(String pickupZip) {
		this.pickupZip = pickupZip;
	}

	public String getDestLocation() {
		return destLocation;
	}

	public void setDestLocation(String destLocation) {
		this.destLocation = destLocation;
	}

	public String getDestAddr() {
		return destAddr;
	}

	public void setDestAddr(String destAddr) {
		this.destAddr = destAddr;
	}

	public String getDestCity() {
		return destCity;
	}

	public void setDestCity(String destCity) {
		this.destCity = destCity;
	}

	public String getDestState() {
		return destState;
	}

	public void setDestState(String destState) {
		this.destState = destState;
	}

	public String getReturnDt() {
		return returnDt;
	}

	public void setReturnDt(String returnDt) {
		this.returnDt = returnDt;
	}

	public String getReturnTime() {
		return returnTime;
	}

	public void setReturnTime(String returnTime) {
		this.returnTime = returnTime;
	}

	public String getSpecialInfo() {
		return specialInfo;
	}

	public void setSpecialInfo(String specialInfo) {
		this.specialInfo = specialInfo;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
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

	public String getSubmittedDatetime() {
		return submittedDatetime;
	}

	public void setSubmittedDatetime(String submittedDatetime) {
		this.submittedDatetime = submittedDatetime;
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

	public String getFinalizedDatetime() {
		return finalizedDatetime;
	}

	public void setFinalizedDatetime(String finalizedDatetime) {
		this.finalizedDatetime = finalizedDatetime;
	}

	public String getPreviousReviewDatetime() {
		return previousReviewDatetime;
	}

	public void setPreviousReviewDatetime(String previousReviewDatetime) {
		this.previousReviewDatetime = previousReviewDatetime;
	}

	public String getReceivedDatetime() {
		return receivedDatetime;
	}

	public void setReceivedDatetime(String receivedDatetime) {
		this.receivedDatetime = receivedDatetime;
	}

	public String getOrganisationName() {
		return organisationName;
	}

	public void setOrganisationName(String organisationName) {
		this.organisationName = organisationName;
	}

	public String getPickupLocationName() {
		return pickupLocationName;
	}

	public void setPickupLocationName(String pickupLocationName) {
		this.pickupLocationName = pickupLocationName;
	}

	public String getRouteName() {
		return routeName;
	}

	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public String getQuoteNo() {
		return quoteNo;
	}

	public void setQuoteNo(String quoteNo) {
		this.quoteNo = quoteNo;
	}

	public String getQuoteDate() {
		return quoteDate;
	}

	public void setQuoteDate(String quoteDate) {
		this.quoteDate = quoteDate;
	}

	public String getJobId() {
		return jobId;
	}

	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getTotalBus() {
		return totalBus;
	}

	public void setTotalBus(String totalBus) {
		this.totalBus = totalBus;
	}

	public String getDriverInfo() {
		return driverInfo;
	}

	public void setDriverInfo(String driverInfo) {
		this.driverInfo = driverInfo;
	}

	public String getConfirmNo() {
		return confirmNo;
	}

	public void setConfirmNo(String confirmNo) {
		this.confirmNo = confirmNo;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getFormStatusAbbrev() {
		return formStatusAbbrev;
	}

	public void setFormStatusAbbrev(String formStatusAbbrev) {
		this.formStatusAbbrev = formStatusAbbrev;
	}

	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

	@Override
	public String toString() {
		return "GetTransportInfoFormResp [formNo=" + formNo + ", formId=" + formId + ", routeNo=" + routeNo
				+ ", tripType=" + tripType + ", tripTypeName=" + tripTypeName + ", tfType=" + tfType + ", formAbbrev="
				+ formAbbrev + ", formType=" + formType + ", formTitle=" + formTitle + ", organisation=" + organisation
				+ ", requestorFname=" + requestorFname + ", requestorLname=" + requestorLname + ", workNo=" + workNo
				+ ", workEmail=" + workEmail + ", accountNo=" + accountNo + ", studentCount=" + studentCount
				+ ", noOfBus=" + noOfBus + ", pickupDt=" + pickupDt + ", pickupTime=" + pickupTime + ", pickupLocation="
				+ pickupLocation + ", pickupAddr=" + pickupAddr + ", pickupCity=" + pickupCity + ", pickupState="
				+ pickupState + ", pickupZip=" + pickupZip + ", destLocation=" + destLocation + ", destAddr=" + destAddr
				+ ", destCity=" + destCity + ", destState=" + destState + ", returnDt=" + returnDt + ", returnTime="
				+ returnTime + ", specialInfo=" + specialInfo + ", routeId=" + routeId + ", initiatedBy=" + initiatedBy
				+ ", initiatedByName=" + initiatedByName + ", submittedDatetime=" + submittedDatetime
				+ ", currentHolder=" + currentHolder + ", formStatusAbbrev=" + formStatusAbbrev + ", formStatus="
				+ formStatus + ", fundStatus=" + fundStatus + ", resubmittedStatus=" + resubmittedStatus
				+ ", updatedOn=" + updatedOn + ", finalizedDatetime=" + finalizedDatetime + ", previousReviewDatetime="
				+ previousReviewDatetime + ", receivedDatetime=" + receivedDatetime + ", organisationName="
				+ organisationName + ", pickupLocationName=" + pickupLocationName + ", routeName=" + routeName
				+ ", quoteNo=" + quoteNo + ", quoteDate=" + quoteDate + ", jobId=" + jobId + ", totalBus=" + totalBus
				+ ", driverInfo=" + driverInfo + ", confirmNo=" + confirmNo + ", contractNo=" + contractNo
				+ ", totalAmount=" + totalAmount + ", rejectionReason=" + rejectionReason + "]";
	}

}
