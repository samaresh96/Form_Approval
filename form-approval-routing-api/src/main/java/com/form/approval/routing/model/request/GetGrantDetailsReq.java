/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetGrantDetailsReq {

    private long formNo;

    public GetGrantDetailsReq() {
    }

    public GetGrantDetailsReq(long formNo) {
        this.formNo = formNo;
    }

    public long getFormNo() {
        return formNo;
    }

    public void setFormNo(long formNo) {
        this.formNo = formNo;
    }

    @Override
    public String toString() {
        return "GetGrantDetailsReq [formNo=" + formNo + "]";
    }
}
