/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.math.BigDecimal;

public class GetPaymentFormDetailsResp {

    private long id;
    private int fiscalYear;
    private String accountNo;
    private BigDecimal amount;
    private String receipient;
    private String note;

    public GetPaymentFormDetailsResp() {
    }

    public GetPaymentFormDetailsResp(long id, int fiscalYear, String accountNo,
                                     BigDecimal amount, String receipient,
                                     String note) {
        this.id = id;
        this.fiscalYear = fiscalYear;
        this.accountNo = accountNo;
        this.amount = amount;
        this.receipient = receipient;
        this.note = note;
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

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReceipient() {
        return receipient;
    }

    public void setReceipient(String receipient) {
        this.receipient = receipient;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "GetPaymentFormDetailsResp [id=" + id +
                ", fiscalYear=" + fiscalYear +
                ", accountNo=" + accountNo +
                ", amount=" + amount +
                ", receipient=" + receipient +
                ", note=" + note + "]";
    }
}
