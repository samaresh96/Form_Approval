/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.math.BigDecimal;

public class GetExtraCompFormDetailsResp {

    private long id;
    private String compType;
    private String empId;
    private String lastName;
    private String firstName;
    private String extracompPosition;
    private int locationId;
    private String effStartDt;
    private String effEndDt;
    private BigDecimal exHour;
    private BigDecimal hourlyComp;
    private BigDecimal totalComp;
    private String fundingSource;
    private String programName;

    public GetExtraCompFormDetailsResp() {
    }

    public GetExtraCompFormDetailsResp(long id, String compType, String empId,
                                       String lastName, String firstName,
                                       String extracompPosition, int locationId,
                                       String effStartDt, String effEndDt,
                                       BigDecimal exHour, BigDecimal hourlyComp,
                                       BigDecimal totalComp, String fundingSource,
                                       String programName) {
        this.id = id;
        this.compType = compType;
        this.empId = empId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.extracompPosition = extracompPosition;
        this.locationId = locationId;
        this.effStartDt = effStartDt;
        this.effEndDt = effEndDt;
        this.exHour = exHour;
        this.hourlyComp = hourlyComp;
        this.totalComp = totalComp;
        this.fundingSource = fundingSource;
        this.programName = programName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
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

    public BigDecimal getExHour() {
        return exHour;
    }

    public void setExHour(BigDecimal exHour) {
        this.exHour = exHour;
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

    @Override
    public String toString() {
        return "GetExtraCompFormDetailsResp [id=" + id +
                ", compType=" + compType +
                ", empId=" + empId +
                ", lastName=" + lastName +
                ", firstName=" + firstName +
                ", extracompPosition=" + extracompPosition +
                ", locationId=" + locationId +
                ", effStartDt=" + effStartDt +
                ", effEndDt=" + effEndDt +
                ", exHour=" + exHour +
                ", hourlyComp=" + hourlyComp +
                ", totalComp=" + totalComp +
                ", fundingSource=" + fundingSource +
                ", programName=" + programName + "]";
    }
}
