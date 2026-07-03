package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DashboardCountRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		DashboardCountResp resp = new DashboardCountResp();

		resp.setNumberOfBuses(10L);
		resp.setTripsUndertaken(50L);
		resp.setTotalDestination(20L);
		resp.setGrantTotalDouble(15000.75);

		assertEquals(10L, resp.getNumberOfBuses());
		assertEquals(50L, resp.getTripsUndertaken());
		assertEquals(20L, resp.getTotalDestination());
		assertEquals(15000.75, resp.getGrantTotalDouble(), 0.001);
	}

	@Test
	public void testParameterizedConstructor() {
		DashboardCountResp resp = new DashboardCountResp(15L, 75L, 30L, 25000.50, 0);

		assertEquals(15L, resp.getNumberOfBuses());
		assertEquals(75L, resp.getTripsUndertaken());
		assertEquals(30L, resp.getTotalDestination());
		assertEquals(25000.50, resp.getGrantTotalDouble(), 0.001);
	}

	@Test
	void testToString() {
		DashboardCountResp resp = new DashboardCountResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
