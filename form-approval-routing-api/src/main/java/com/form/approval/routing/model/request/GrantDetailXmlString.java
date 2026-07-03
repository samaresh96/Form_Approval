/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.math.BigDecimal;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class GrantDetailXmlString {

	@JacksonXmlProperty(localName = "grantDetailsID")
    private long grantDetailsID;
    private int fiscalYear;
    private String grantDescription;
    private String contactPeriod;
    private BigDecimal grantAmount;
    private String receivingDept;
    private String accountNo;
    private String indicator;

    public GrantDetailXmlString() {

    }

    public GrantDetailXmlString(
            long grantDetailsId,
            int fiscalYear,
            String grantDescription,
            String contactPeriod,
            BigDecimal grantAmount,
            String receivingDept,
            String accountNo,
            String indicator) {

        this.grantDetailsID = grantDetailsId;
        this.fiscalYear = fiscalYear;
        this.grantDescription = grantDescription;
        this.contactPeriod = contactPeriod;
        this.grantAmount = grantAmount;
        this.receivingDept = receivingDept;
        this.accountNo = accountNo;
        this.indicator = indicator;
    }

    /**
     * @return the grantDetailId
     */
    public long getGrantDetailsId() {
        return grantDetailsID;
    }

    /**
     * @param grantDetailId the grantDetailId to set
     */
    public void setGrantDetailsId(long grantDetailsID) {
        this.grantDetailsID = grantDetailsID;
    }

    /**
     * @return the fiscalYear
     */
    public int getFiscalYear() {
        return fiscalYear;
    }

    /**
     * @param fiscalYear the fiscalYear to set
     */
    public void setFiscalYear(int fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    /**
     * @return the grantDescription
     */
    public String getGrantDescription() {
        return grantDescription;
    }

    /**
     * @param grantDescription the grantDescription to set
     */
    public void setGrantDescription(String grantDescription) {
        this.grantDescription = grantDescription;
    }

    /**
     * @return the contactPeriod
     */
    public String getContactPeriod() {
        return contactPeriod;
    }

    /**
     * @param contactPeriod the contactPeriod to set
     */
    public void setContactPeriod(String contactPeriod) {
        this.contactPeriod = contactPeriod;
    }

    /**
     * @return the grantAmount
     */
    public BigDecimal getGrantAmount() {
        return grantAmount;
    }

    /**
     * @param grantAmount the grantAmount to set
     */
    public void setGrantAmount(BigDecimal grantAmount) {
        this.grantAmount = grantAmount;
    }

    /**
     * @return the receivingDept
     */
    public String getReceivingDept() {
        return receivingDept;
    }

    /**
     * @param receivingDept the receivingDept to set
     */
    public void setReceivingDept(String receivingDept) {
        this.receivingDept = receivingDept;
    }

    /**
     * @return the accountNo
     */
    public String getAccountNo() {
        return accountNo;
    }

    /**
     * @param accountNo the accountNo to set
     */
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    /**
     * @return the indicator
     */
    public String getIndicator() {
        return indicator;
    }

    /**
     * @param indicator the indicator to set
     */
    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    @Override
    public String toString() {
        return "GrantDetailXmlString [grantDetailsID=" + grantDetailsID
                + ", fiscalYear=" + fiscalYear
                + ", grantDescription=" + grantDescription
                + ", contactPeriod=" + contactPeriod
                + ", grantAmount=" + grantAmount
                + ", receivingDept=" + receivingDept
                + ", accountNo=" + accountNo
                + ", indicator=" + indicator + "]";
    }
}
