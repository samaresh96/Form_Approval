package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateQuoteDetailsRequestTest {

	@Test
	public void testNoArgsConstructor() {
		UpdateQuoteDetailsRequest request = new UpdateQuoteDetailsRequest();
		assertNotNull(request);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest();

		req.setFormNo(1001L);
		req.setOrganisation(10);
		req.setWorkNo("WN123");
		req.setWorkEmail("test@example.com");
		req.setPickupDt("2026-02-19");
		req.setPickupTime("08:00");
		req.setPickupLocation(1);
		req.setPickupAddr("123 Street");
		req.setPickupCity("CityX");
		req.setPickupState("StateY");
		req.setPickupZip("12345");
		req.setDestLocation("DestLoc");
		req.setDestAddr("456 Avenue");
		req.setDestCity("CityY");
		req.setDestState("StateZ");
		req.setReturnDt("2026-02-20");
		req.setReturnTime("18:00");
		req.setUserId(2001L);

		req.setPaymentIndicator("P");
		req.setPaymentId(3001L);
		req.setBusQty(2);
		req.setBusType("MiniBus");
		req.setNoOfHour(new BigDecimal("5.5"));
		req.setCostRate(new BigDecimal("100.50"));
		req.setTotalAmt(new BigDecimal("550.25"));
		req.setTotalPay(new BigDecimal("550.25"));

		req.setQuoteIndicator("Q");
		req.setQuoteId(4001L);
		req.setDriverId("D123");

		req.setTripType("RoundTrip");
		req.setSpecialInfo("Info");
		req.setTotalBus(2);
		req.setCallform("CF1");
		req.setFirstName("John");
		req.setLastName("Doe");

		assertEquals(1001L, req.getFormNo());
		assertEquals(10, req.getOrganisation());
		assertEquals("WN123", req.getWorkNo());
		assertEquals("test@example.com", req.getWorkEmail());
		assertEquals("2026-02-19", req.getPickupDt());
		assertEquals("08:00", req.getPickupTime());
		assertEquals(1, req.getPickupLocation());
		assertEquals("123 Street", req.getPickupAddr());
		assertEquals("CityX", req.getPickupCity());
		assertEquals("StateY", req.getPickupState());
		assertEquals("12345", req.getPickupZip());
		assertEquals("DestLoc", req.getDestLocation());
		assertEquals("456 Avenue", req.getDestAddr());
		assertEquals("CityY", req.getDestCity());
		assertEquals("StateZ", req.getDestState());
		assertEquals("2026-02-20", req.getReturnDt());
		assertEquals("18:00", req.getReturnTime());
		assertEquals(2001L, req.getUserId());

		assertEquals("P", req.getPaymentIndicator());
		assertEquals(3001L, req.getPaymentId());
		assertEquals(2, req.getBusQty());
		assertEquals("MiniBus", req.getBusType());
		assertEquals(new BigDecimal("5.5"), req.getNoOfHour());
		assertEquals(new BigDecimal("100.50"), req.getCostRate());
		assertEquals(new BigDecimal("550.25"), req.getTotalAmt());
		assertEquals(new BigDecimal("550.25"), req.getTotalPay());

		assertEquals("Q", req.getQuoteIndicator());
		assertEquals(4001L, req.getQuoteId());
		assertEquals("D123", req.getDriverId());

		assertEquals("RoundTrip", req.getTripType());
		assertEquals("Info", req.getSpecialInfo());
		assertEquals(2, req.getTotalBus());
		assertEquals("CF1", req.getCallform());
		assertEquals("John", req.getFirstName());
		assertEquals("Doe", req.getLastName());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest(1002L, 20, "WN456", "user@example.com",
				"2026-03-01", "09:00", 2, "789 Road", "CityA", "StateB", "54321", "DestLoc2", "101 Avenue", "CityB",
				"StateC", "2026-03-02", "17:00", 3002L, "PI", 4002L, 3, "BusType2", new BigDecimal("6.0"),
				new BigDecimal("120.00"), new BigDecimal("720.00"), new BigDecimal("720.00"), "QI", 5002L, "D456",
				"OneWay", "Special", 3, "CF2", "Alice", "Smith");

		assertEquals(1002L, req.getFormNo());
		assertEquals(20, req.getOrganisation());
		assertEquals("WN456", req.getWorkNo());
		assertEquals("user@example.com", req.getWorkEmail());
		assertEquals("2026-03-01", req.getPickupDt());
		assertEquals("09:00", req.getPickupTime());
		assertEquals(2, req.getPickupLocation());
		assertEquals("789 Road", req.getPickupAddr());
		assertEquals("CityA", req.getPickupCity());
		assertEquals("StateB", req.getPickupState());
		assertEquals("54321", req.getPickupZip());
		assertEquals("DestLoc2", req.getDestLocation());
		assertEquals("101 Avenue", req.getDestAddr());
		assertEquals("CityB", req.getDestCity());
		assertEquals("StateC", req.getDestState());
		assertEquals("2026-03-02", req.getReturnDt());
		assertEquals("17:00", req.getReturnTime());
		assertEquals(3002L, req.getUserId());

		assertEquals("PI", req.getPaymentIndicator());
		assertEquals(4002L, req.getPaymentId());
		assertEquals(3, req.getBusQty());
		assertEquals("BusType2", req.getBusType());
		assertEquals(new BigDecimal("6.0"), req.getNoOfHour());
		assertEquals(new BigDecimal("120.00"), req.getCostRate());
		assertEquals(new BigDecimal("720.00"), req.getTotalAmt());
		assertEquals(new BigDecimal("720.00"), req.getTotalPay());

		assertEquals("QI", req.getQuoteIndicator());
		assertEquals(5002L, req.getQuoteId());
		assertEquals("D456", req.getDriverId());

		assertEquals("OneWay", req.getTripType());
		assertEquals("Special", req.getSpecialInfo());
		assertEquals(3, req.getTotalBus());
		assertEquals("CF2", req.getCallform());
		assertEquals("Alice", req.getFirstName());
		assertEquals("Smith", req.getLastName());
	}

	@Test
	void testToString() {
		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, req.toString());
	}

}
