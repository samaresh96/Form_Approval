package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetQuoteInfoRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetQuoteInfoResp resp = new GetQuoteInfoResp();

		resp.setQuoteId(1L);
		resp.setFormNo(100L);
		resp.setPaymentId(200L);
		resp.setAccountNo("ACC001");
		resp.setOrganizationId(10);
		resp.setOrganization("OrgName");
		resp.setQuoteNo("Q123");
		resp.setDateTime("2026-02-14 10:00");
		resp.setContractNo("CN123");
		resp.setJobId("J001");
		resp.setFirstName("John");
		resp.setLastName("Doe");
		resp.setTripType("OneWay");
		resp.setWorkNo("1234567890");
		resp.setWorkEmail("john@test.com");
		resp.setPickupDate("2026-03-01");
		resp.setPickupTime("08:00");
		resp.setPickupLocation(1);
		resp.setPickupLocationName("PickupA");
		resp.setPickupAddress("123 Street");
		resp.setPickupCity("CityA");
		resp.setPickupState("StateA");
		resp.setPickupZip("12345");
		resp.setReturnDate("2026-03-02");
		resp.setReturnTime("17:00");
		resp.setDestinationLocation("DestA");
		resp.setDestinationAddress("456 Avenue");
		resp.setDestinationCity("CityB");
		resp.setDestinationState("StateB");
		resp.setQty(2);
		resp.setBusType("Luxury");
		resp.setHours(5.5);
		resp.setCost(100.0);
		resp.setTotal(550.0);
		resp.setTotalPay(600.0);
		resp.setEnteredBy("Admin");
		resp.setViewing("Yes");
		resp.setTotalBus(2);
		resp.setSpecialInfo("None");
		resp.setDriverId("D001");
		resp.setConfirmNo("CONF123");

		assertEquals(1L, resp.getQuoteId());
		assertEquals(100L, resp.getFormNo());
		assertEquals(200L, resp.getPaymentId());
		assertEquals("ACC001", resp.getAccountNo());
		assertEquals(10, resp.getOrganizationId());
		assertEquals("OrgName", resp.getOrganization());
		assertEquals("Q123", resp.getQuoteNo());
		assertEquals("2026-02-14 10:00", resp.getDateTime());
		assertEquals("CN123", resp.getContractNo());
		assertEquals("J001", resp.getJobId());
		assertEquals("John", resp.getFirstName());
		assertEquals("Doe", resp.getLastName());
		assertEquals("OneWay", resp.getTripType());
		assertEquals("1234567890", resp.getWorkNo());
		assertEquals("john@test.com", resp.getWorkEmail());
		assertEquals("2026-03-01", resp.getPickupDate());
		assertEquals("08:00", resp.getPickupTime());
		assertEquals(1, resp.getPickupLocation());
		assertEquals("PickupA", resp.getPickupLocationName());
		assertEquals("123 Street", resp.getPickupAddress());
		assertEquals("CityA", resp.getPickupCity());
		assertEquals("StateA", resp.getPickupState());
		assertEquals("12345", resp.getPickupZip());
		assertEquals("2026-03-02", resp.getReturnDate());
		assertEquals("17:00", resp.getReturnTime());
		assertEquals("DestA", resp.getDestinationLocation());
		assertEquals("456 Avenue", resp.getDestinationAddress());
		assertEquals("CityB", resp.getDestinationCity());
		assertEquals("StateB", resp.getDestinationState());
		assertEquals(2, resp.getQty());
		assertEquals("Luxury", resp.getBusType());
		assertEquals(5.5, resp.getHours(), 0.001);
		assertEquals(100.0, resp.getCost(), 0.001);
		assertEquals(550.0, resp.getTotal(), 0.001);
		assertEquals(600.0, resp.getTotalPay(), 0.001);
		assertEquals("Admin", resp.getEnteredBy());
		assertEquals("Yes", resp.getViewing());
		assertEquals(2, resp.getTotalBus());
		assertEquals("None", resp.getSpecialInfo());
		assertEquals("D001", resp.getDriverId());
		assertEquals("CONF123", resp.getConfirmNo());
	}

	@Test
	public void testParameterizedConstructor() {
		GetQuoteInfoResp resp = new GetQuoteInfoResp(1L, 100L, 200L, 0, "ACC001", 10, "OrgName", "Q123",
				"2026-02-14 10:00", "CN123", "J001", "John", "Doe", "OneWay", "1234567890", "john@test.com",
				"2026-03-01", "08:00", 1, "PickupA", "123 Street", "CityA", "StateA", "12345", "2026-03-02", "17:00",
				"DestA", "456 Avenue", "CityB", "StateB", 2, "Luxury", 5.5, 100.0, 550.0, 600.0, "Admin", "Yes", 2,
				"None", "D001", "CONF123");

		assertEquals(1L, resp.getQuoteId());
		assertEquals("Luxury", resp.getBusType());
		assertEquals(550.0, resp.getTotal(), 0.001);
		assertEquals("CONF123", resp.getConfirmNo());
	}

	@Test
	void testToString() {
		GetQuoteInfoResp resp = new GetQuoteInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
