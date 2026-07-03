/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.math.BigDecimal;

public class GetGrantFormDetailsResp {

    private long id;
    private int fiscalYear;
    private String grantDescription;
    private String contactPeriod;
    private BigDecimal grantAmount;
    private String receivingDept;
    private String accountNo;

    public GetGrantFormDetailsResp() {
    }

    public GetGrantFormDetailsResp(long id, int fiscalYear, String grantDescription,
                                   String contactPeriod, BigDecimal grantAmount,
                                   String receivingDept, String accountNo) {
        this.id = id;
        this.fiscalYear = fiscalYear;
        this.grantDescription = grantDescription;
        this.contactPeriod = contactPeriod;
        this.grantAmount = grantAmount;
        this.receivingDept = receivingDept;
        this.accountNo = accountNo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(int fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public String getGrantDescription() {
        return grantDescription;
    }

    public void setGrantDescription(String grantDescription) {
        this.grantDescription = grantDescription;
    }

    public String getContactPeriod() {
        return contactPeriod;
    }

    public void setContactPeriod(String contactPeriod) {
        this.contactPeriod = contactPeriod;
    }

    public BigDecimal getGrantAmount() {
        return grantAmount;
    }

    public void setGrantAmount(BigDecimal grantAmount) {
        this.grantAmount = grantAmount;
    }

    public String getReceivingDept() {
        return receivingDept;
    }

    public void setReceivingDept(String receivingDept) {
        this.receivingDept = receivingDept;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    @Override
    public String toString() {
        return "GetGrantFormDetailsResp [id=" + id +
                ", fiscalYear=" + fiscalYear +
                ", grantDescription=" + grantDescription +
                ", contactPeriod=" + contactPeriod +
                ", grantAmount=" + grantAmount +
                ", receivingDept=" + receivingDept +
                ", accountNo=" + accountNo + "]";
    }
}