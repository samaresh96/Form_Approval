/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

public class UpdateExtraCompFormDetailsReq {

    private String indicator;
    private long formNo;
    private long formId;
    private String formTitle;
    private String rationale;
    private String recommendation;
    private long routeId;
    private long organisedBy;
    private int locationId;
    private String resolutionType;
    private long initiatedBy;
    private String formStatus;
    private List<ExtraCompDetailXmlString> extracompDetailList;

    public UpdateExtraCompFormDetailsReq() {
    }

    public UpdateExtraCompFormDetailsReq(
            String indicator,
            long formNo,
            long formId,
            String formTitle,
            String rationale,
            String recommendation,
            long routeId,
            long organisedBy,
            int locationId,
            String resolutionType,
            long initiatedBy,
            String formStatus,
            List<ExtraCompDetailXmlString> extracompDetailList) {

        this.indicator = indicator;
        this.formNo = formNo;
        this.formId = formId;
        this.formTitle = formTitle;
        this.rationale = rationale;
        this.recommendation = recommendation;
        this.routeId = routeId;
        this.organisedBy = organisedBy;
        this.locationId = locationId;
        this.resolutionType = resolutionType;
        this.initiatedBy = initiatedBy;
        this.formStatus = formStatus;
        this.extracompDetailList = extracompDetailList;
    }

    public String getIndicator() {
        return indicator;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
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

    public long getInitiatedBy() {
        return initiatedBy;
    }

    public void setInitiatedBy(long initiatedBy) {
        this.initiatedBy = initiatedBy;
    }

    public String getFormStatus() {
        return formStatus;
    }

    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus;
    }

    public List<ExtraCompDetailXmlString> getExtracompDetailList() {
        return extracompDetailList;
    }

    public void setExtracompDetailList(List<ExtraCompDetailXmlString> extracompDetailList) {
        this.extracompDetailList = extracompDetailList;
    }

    @Override
    public String toString() {
        return "UpdateExtraCompFormDetailsReq [indicator=" + indicator +
                ", formNo=" + formNo +
                ", formId=" + formId +
                ", formTitle=" + formTitle +
                ", rationale=" + rationale +
                ", recommendation=" + recommendation +
                ", routeId=" + routeId +
                ", organisedBy=" + organisedBy +
                ", locationId=" + locationId +
                ", resolutionType=" + resolutionType +
                ", initiatedBy=" + initiatedBy +
                ", formStatus=" + formStatus +
                ", extracompDetailList=" + extracompDetailList +
                "]";
    }
}
