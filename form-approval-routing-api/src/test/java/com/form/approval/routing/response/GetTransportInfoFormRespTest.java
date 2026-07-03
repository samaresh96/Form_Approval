package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetTransportInfoFormRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetTransportInfoFormResp resp = new GetTransportInfoFormResp();

		resp.setFormNo(1L);
		resp.setFormId(100L);
		resp.setTripType("OneWay");
		resp.setTfType("TypeA");
		resp.setFormAbbrev("TFA");
		resp.setFormType("Transport");
		resp.setFormTitle("School Trip");
		resp.setOrganisation(10);
		resp.setRequestorFname("John");
		resp.setRequestorLname("Doe");
		resp.setWorkNo("1234567890");
		resp.setWorkEmail("john.doe@test.com");
		resp.setAccountNo("ACC001");
		resp.setStudentCount(30);
		resp.setNoOfBus(2);
		resp.setPickupDt("2026-02-01");
		resp.setPickupTime("08:00");
		resp.setPickupLocation(1);
		resp.setPickupAddr("123 Street");
		resp.setPickupCity("CityA");
		resp.setPickupState("StateA");
		resp.setPickupZip("12345");
		resp.setDestLocation("DestinationA");
		resp.setDestAddr("456 Avenue");
		resp.setDestCity("CityB");
		resp.setDestState("StateB");
		resp.setReturnDt("2026-02-02");
		resp.setReturnTime("17:00");
		resp.setSpecialInfo("None");
		resp.setRouteId(5L);
		resp.setInitiatedBy(20L);
		resp.setInitiatedByName("Admin");
		resp.setSubmittedDatetime("2026-01-20 10:00");
		resp.setCurrentHolder(30L);
		resp.setFormStatus("Submitted");
		resp.setFundStatus("Approved");
		resp.setResubmittedStatus("No");
		resp.setUpdatedOn("2026-01-21");
		resp.setFinalizedDatetime("2026-01-22");
		resp.setPreviousReviewDatetime("2026-01-21");
		resp.setReceivedDatetime("2026-01-20");
		resp.setOrganisationName("OrgName");
		resp.setPickupLocationName("PickupName");
		resp.setRouteName("Route1");
		resp.setQuoteNo("Q123");
		resp.setQuoteDate("2026-01-19");
		resp.setJobId("J001");
		resp.setTotalBus("2");
		resp.setDriverInfo("Driver A");
		resp.setConfirmNo("C123");
		resp.setContractNo("CN123");

		assertEquals(1L, resp.getFormNo());
		assertEquals(100L, resp.getFormId());
		assertEquals("OneWay", resp.getTripType());
		assertEquals("TypeA", resp.getTfType());
		assertEquals("TFA", resp.getFormAbbrev());
		assertEquals("Transport", resp.getFormType());
		assertEquals("School Trip", resp.getFormTitle());
		assertEquals(10, resp.getOrganisation());
		assertEquals("John", resp.getRequestorFname());
		assertEquals("Doe", resp.getRequestorLname());
		assertEquals("1234567890", resp.getWorkNo());
		assertEquals("john.doe@test.com", resp.getWorkEmail());
		assertEquals("ACC001", resp.getAccountNo());
		assertEquals(30, resp.getStudentCount());
		assertEquals(2, resp.getNoOfBus());
		assertEquals("2026-02-01", resp.getPickupDt());
		assertEquals("08:00", resp.getPickupTime());
		assertEquals(1, resp.getPickupLocation());
		assertEquals("123 Street", resp.getPickupAddr());
		assertEquals("CityA", resp.getPickupCity());
		assertEquals("StateA", resp.getPickupState());
		assertEquals("12345", resp.getPickupZip());
		assertEquals("DestinationA", resp.getDestLocation());
		assertEquals("456 Avenue", resp.getDestAddr());
		assertEquals("CityB", resp.getDestCity());
		assertEquals("StateB", resp.getDestState());
		assertEquals("2026-02-02", resp.getReturnDt());
		assertEquals("17:00", resp.getReturnTime());
		assertEquals("None", resp.getSpecialInfo());
		assertEquals(5L, resp.getRouteId());
		assertEquals(20L, resp.getInitiatedBy());
		assertEquals("Admin", resp.getInitiatedByName());
		assertEquals("2026-01-20 10:00", resp.getSubmittedDatetime());
		assertEquals(30L, resp.getCurrentHolder());
		assertEquals("Submitted", resp.getFormStatus());
		assertEquals("Approved", resp.getFundStatus());
		assertEquals("No", resp.getResubmittedStatus());
		assertEquals("2026-01-21", resp.getUpdatedOn());
		assertEquals("2026-01-22", resp.getFinalizedDatetime());
		assertEquals("2026-01-21", resp.getPreviousReviewDatetime());
		assertEquals("2026-01-20", resp.getReceivedDatetime());
		assertEquals("OrgName", resp.getOrganisationName());
		assertEquals("PickupName", resp.getPickupLocationName());
		assertEquals("Route1", resp.getRouteName());
		assertEquals("Q123", resp.getQuoteNo());
		assertEquals("2026-01-19", resp.getQuoteDate());
		assertEquals("J001", resp.getJobId());
		assertEquals("2", resp.getTotalBus());
		assertEquals("Driver A", resp.getDriverInfo());
		assertEquals("C123", resp.getConfirmNo());
		assertEquals("CN123", resp.getContractNo());
	}

	@Test
	public void testParameterizedConstructor() {
		GetTransportInfoFormResp resp = new GetTransportInfoFormResp(1L, 100L, 0, "OneWay", "TypeA", "TFA", "Transport",
				"School Trip", null, 10, "John", "Doe", "1234567890", "john.doe@test.com", "ACC001", 30, 2, "2026-02-01",
				"08:00", 1, "123 Street", "CityA", "StateA", "12345", "DestinationA", "456 Avenue", "CityB", "StateB",
				"2026-02-02", "17:00", "None", 5L, 20L, "Admin", "2026-01-20 10:00", 30L, "Submitted", "Approved", "No",
				"2026-01-21", "2026-01-22", "2026-01-21", "2026-01-20", "OrgName", "PickupName", "Route1", "Q123",
				"2026-01-19", "J001", "2", "Driver A", "C123", "CN123", null, 0, null);

		assertEquals(1L, resp.getFormNo());
		assertEquals(100L, resp.getFormId());
		assertEquals("OneWay", resp.getTripType());
		assertEquals("CN123", resp.getContractNo());
		assertEquals("Driver A", resp.getDriverInfo());
	}

	@Test
	void testToString() {
		GetTransportInfoFormResp resp = new GetTransportInfoFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
