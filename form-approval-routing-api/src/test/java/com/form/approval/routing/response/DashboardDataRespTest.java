package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DashboardDataRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {

		DashboardDataResp resp = new DashboardDataResp();

		resp.setSlNo("1");
		resp.setId(100L);
		resp.setContractNo("CN001");
		resp.setPickupLocation("New York");
		resp.setDestinationLocation("Boston");
		resp.setBusType("Luxury");
		resp.setDriverName("John Doe");
		resp.setTotalDuration("5 hours");
		resp.setTotalCost("500");

		assertEquals("1", resp.getSlNo());
		assertEquals(100L, resp.getId());
		assertEquals("CN001", resp.getContractNo());
		assertEquals("New York", resp.getPickupLocation());
		assertEquals("Boston", resp.getDestinationLocation());
		assertEquals("Luxury", resp.getBusType());
		assertEquals("John Doe", resp.getDriverName());
		assertEquals("5 hours", resp.getTotalDuration());
		assertEquals("500", resp.getTotalCost());
	}

	@Test
	public void testParameterizedConstructor() {

		DashboardDataResp resp = new DashboardDataResp("2", 200L, "CN002", "Chicago", "Detroit", "Standard",
				"Jane Smith", "4 hours", "300");

		assertEquals("2", resp.getSlNo());
		assertEquals(200L, resp.getId());
		assertEquals("CN002", resp.getContractNo());
		assertEquals("Chicago", resp.getPickupLocation());
		assertEquals("Detroit", resp.getDestinationLocation());
		assertEquals("Standard", resp.getBusType());
		assertEquals("Jane Smith", resp.getDriverName());
		assertEquals("4 hours", resp.getTotalDuration());
		assertEquals("300", resp.getTotalCost());
	}

	@Test
	void testToString() {

		DashboardDataResp resp = new DashboardDataResp("1", 100L, "CN001", "New York", "Boston", "Luxury", "John Doe",
				"5 hours", "500");

		String expected = "DashboardDataResp [slNo=1, id=100, contractNo=CN001, pickupLocation=New York, destinationLocation=Boston, busType=Luxury, driverName=John Doe, totalDuration=5 hours, totalCost=500]";

		assertEquals(expected, resp.toString());
	}
}