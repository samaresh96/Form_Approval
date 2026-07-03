/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class DashboardCountResp {
	private long numberOfBuses;
	private long tripsUndertaken;
	private long totalDestination;
	private double grantTotalDouble;
	private long noOfQuoteAreNotContract;

	public DashboardCountResp() {
	}

	public DashboardCountResp(long numberOfBuses, long tripsUndertaken, long totalDestination, double grantTotalDouble,
			long noOfQuoteAreNotContract) {
		this.numberOfBuses = numberOfBuses;
		this.tripsUndertaken = tripsUndertaken;
		this.totalDestination = totalDestination;
		this.grantTotalDouble = grantTotalDouble;
		this.noOfQuoteAreNotContract = noOfQuoteAreNotContract;
	}

	public long getNumberOfBuses() {
		return numberOfBuses;
	}

	public void setNumberOfBuses(long numberOfBuses) {
		this.numberOfBuses = numberOfBuses;
	}

	public long getTripsUndertaken() {
		return tripsUndertaken;
	}

	public void setTripsUndertaken(long tripsUndertaken) {
		this.tripsUndertaken = tripsUndertaken;
	}

	public long getTotalDestination() {
		return totalDestination;
	}

	public void setTotalDestination(long totalDestination) {
		this.totalDestination = totalDestination;
	}

	public double getGrantTotalDouble() {
		return grantTotalDouble;
	}

	public void setGrantTotalDouble(double grantTotalDouble) {
		this.grantTotalDouble = grantTotalDouble;
	}
	
	public long getNoOfQuoteAreNotContract() {
		return noOfQuoteAreNotContract;
	}

	public void setNoOfQuoteAreNotContract(long noOfQuoteAreNotContract) {
		this.noOfQuoteAreNotContract = noOfQuoteAreNotContract;
	}


	@Override
	public String toString() {
		return "DashboardCountResp [numberOfBuses=" + numberOfBuses + ", tripsUndertaken=" + tripsUndertaken
				+ ", totalDestination=" + totalDestination + ", grantTotalDouble=" + grantTotalDouble
				+ ", noOfQuoteAreNotContract=" + noOfQuoteAreNotContract + "]";
	}

}
