/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UpdateDriverDetailRequest {

    private String indicator;
    private long id;
    private long driverId;
    private String driverName;
    private long userId;
    private boolean isActive;

    public UpdateDriverDetailRequest() {
    }

    public UpdateDriverDetailRequest(String indicator, long id, long driverId,
                                     String driverName, long userId, boolean isActive) {
        this.indicator = indicator;
        this.id = id;
        this.driverId = driverId;
        this.driverName = driverName;
        this.userId = userId;
        this.isActive = isActive;
    }

    public String getIndicator() {
        return indicator;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getDriverId() {
        return driverId;
    }

    public void setDriverId(long driverId) {
        this.driverId = driverId;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "UpdateDriverDetailRequest [indicator=" + indicator
                + ", id=" + id
                + ", driverId=" + driverId
                + ", driverName=" + driverName
                + ", userId=" + userId
                + ", isActive=" + isActive
                + "]";
    }
}
