/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.math.BigDecimal;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class ExtraCompDetailXmlString {

    @JacksonXmlProperty(localName = "extracompDetailsID")
    private long extracompDetailsId;

    @JacksonXmlProperty(localName = "compType")
    private String compType;

    @JacksonXmlProperty(localName = "empId")
    private String empId;

    @JacksonXmlProperty(localName = "lastName")
    private String lastName;

    @JacksonXmlProperty(localName = "firstName")
    private String firstName;

    @JacksonXmlProperty(localName = "extracompPosition")
    private String extracompPosition;

    @JacksonXmlProperty(localName = "locationId")
    private Integer locationId;

    @JacksonXmlProperty(localName = "effStartDt")
    private String effStartDt; // dd.MM.yyyy

    @JacksonXmlProperty(localName = "effEndDt")
    private String effEndDt; // dd.MM.yyyy

    @JacksonXmlProperty(localName = "exFour")
    private BigDecimal exFour;

    @JacksonXmlProperty(localName = "hourlyComp")
    private BigDecimal hourlyComp;

    @JacksonXmlProperty(localName = "totalComp")
    private BigDecimal totalComp;

    @JacksonXmlProperty(localName = "fundingSource")
    private String fundingSource;

    @JacksonXmlProperty(localName = "programName")
    private String programName;

    @JacksonXmlProperty(localName = "indicator")
    private String indicator; // I / D

    public ExtraCompDetailXmlString() {
    }

    public ExtraCompDetailXmlString(long extracompDetailsId, String compType, String empId,
                                    String lastName, String firstName, String extracompPosition,
                                    Integer locationId, String effStartDt, String effEndDt,
                                    BigDecimal exFour, BigDecimal hourlyComp, BigDecimal totalComp,
                                    String fundingSource, String programName, String indicator) {
        this.extracompDetailsId = extracompDetailsId;
        this.compType = compType;
        this.empId = empId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.extracompPosition = extracompPosition;
        this.locationId = locationId;
        this.effStartDt = effStartDt;
        this.effEndDt = effEndDt;
        this.exFour = exFour;
        this.hourlyComp = hourlyComp;
        this.totalComp = totalComp;
        this.fundingSource = fundingSource;
        this.programName = programName;
        this.indicator = indicator;
    }

    public long getExtracompDetailsId() {
        return extracompDetailsId;
    }

    public void setExtracompDetailsId(long extracompDetailsId) {
        this.extracompDetailsId = extracompDetailsId;
    }

    public String getCompType() {
        return compType;
    }

    public void setCompType(String compType) {
        this.compType = compType;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getExtracompPosition() {
        return extracompPosition;
    }

    public void setExtracompPosition(String extracompPosition) {
        this.extracompPosition = extracompPosition;
    }

    public Integer getLocationId() {
        return locationId;
    }

    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }

    public String getEffStartDt() {
        return effStartDt;
    }

    public void setEffStartDt(String effStartDt) {
        this.effStartDt = effStartDt;
    }

    public String getEffEndDt() {
        return effEndDt;
    }

    public void setEffEndDt(String effEndDt) {
        this.effEndDt = effEndDt;
    }

    public BigDecimal getExFour() {
        return exFour;
    }

    public void setExFour(BigDecimal exFour) {
        this.exFour = exFour;
    }

    public BigDecimal getHourlyComp() {
        return hourlyComp;
    }

    public void setHourlyComp(BigDecimal hourlyComp) {
        this.hourlyComp = hourlyComp;
    }

    public BigDecimal getTotalComp() {
        return totalComp;
    }

    public void setTotalComp(BigDecimal totalComp) {
        this.totalComp = totalComp;
    }

    public String getFundingSource() {
        return fundingSource;
    }

    public void setFundingSource(String fundingSource) {
        this.fundingSource = fundingSource;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getIndicator() {
        return indicator;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    @Override
    public String toString() {
        return "ExtraCompDetailXmlString [extracompDetailsId=" + extracompDetailsId +
                ", compType=" + compType +
                ", empId=" + empId +
                ", lastName=" + lastName +
                ", firstName=" + firstName +
                ", extracompPosition=" + extracompPosition +
                ", locationId=" + locationId +
                ", effStartDt=" + effStartDt +
                ", effEndDt=" + effEndDt +
                ", exFour=" + exFour +
                ", hourlyComp=" + hourlyComp +
                ", totalComp=" + totalComp +
                ", fundingSource=" + fundingSource +
                ", programName=" + programName +
                ", indicator=" + indicator + "]";
    }
}
