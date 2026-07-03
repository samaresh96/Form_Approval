package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TravelFormInfoRespTest {

	TravelFormInfoResp travelForm;

	@Before
	public void setUp() {
		travelForm = new TravelFormInfoResp();
	}

	@Test
	public void testSettersAndGetters() {
		TravelFormInfoResp travelForm = new TravelFormInfoResp();
		travelForm.setFormNo(1L);
		travelForm.setFormId(2L);
		travelForm.setFormTitle("Travel Request");
		travelForm.setRationale("Office Visit");
		travelForm.setRecommendation("Approved");
		travelForm.setRouteId(3L);
		travelForm.setOrganisedBy(4L);
		travelForm.setLocationId(101);
		travelForm.setResolutionType("AUTO");
		travelForm.setInitiatedBy(5L);
		travelForm.setInitiatedByName("Alice");
		travelForm.setIntitiatedOn("2025-01-01");
		travelForm.setCurrentHolder(6L);
		travelForm.setFormStatus("PENDING");
		travelForm.setFundStatus("AVAILABLE");
		travelForm.setResubmittedStatus("NO");
		travelForm.setUpdatedOn("2025-01-02");

		assertEquals(1L, travelForm.getFormNo());
		assertEquals(2L, travelForm.getFormId());
		assertEquals("Travel Request", travelForm.getFormTitle());
		assertEquals("Office Visit", travelForm.getRationale());
		assertEquals("Approved", travelForm.getRecommendation());
		assertEquals(3L, travelForm.getRouteId());
		assertEquals(4L, travelForm.getOrganisedBy());
		assertEquals(101, travelForm.getLocationId());
		assertEquals("AUTO", travelForm.getResolutionType());
		assertEquals(5L, travelForm.getInitiatedBy());
		assertEquals("Alice", travelForm.getInitiatedByName());
		assertEquals("2025-01-01", travelForm.getIntitiatedOn());
		assertEquals(6L, travelForm.getCurrentHolder());
		assertEquals("PENDING", travelForm.getFormStatus());
		assertEquals("AVAILABLE", travelForm.getFundStatus());
		assertEquals("NO", travelForm.getResubmittedStatus());
		assertEquals("2025-01-02", travelForm.getUpdatedOn());
	}

	@Test
	public void testParameterizedConstructor() {

		TravelFormInfoResp travelForm = new TravelFormInfoResp(10L, 20L, "Business Travel", "Client Meeting",
				"Recommended", 30L, 40L, 201, "MANUAL", 50L, "Bob", "2025-02-01", 60L, "APPROVED", "ALLOCATED", "YES",
				"2025-02-02");

		assertEquals(10L, travelForm.getFormNo());
		assertEquals(20L, travelForm.getFormId());
		assertEquals("Business Travel", travelForm.getFormTitle());
		assertEquals("Client Meeting", travelForm.getRationale());
		assertEquals("Recommended", travelForm.getRecommendation());
		assertEquals(30L, travelForm.getRouteId());
		assertEquals(40L, travelForm.getOrganisedBy());
		assertEquals(201, travelForm.getLocationId());
		assertEquals("MANUAL", travelForm.getResolutionType());
		assertEquals(50L, travelForm.getInitiatedBy());
		assertEquals("Bob", travelForm.getInitiatedByName());
		assertEquals("2025-02-01", travelForm.getIntitiatedOn());
		assertEquals(60L, travelForm.getCurrentHolder());
		assertEquals("APPROVED", travelForm.getFormStatus());
		assertEquals("ALLOCATED", travelForm.getFundStatus());
		assertEquals("YES", travelForm.getResubmittedStatus());
		assertEquals("2025-02-02", travelForm.getUpdatedOn());
	}

	@Test
	void testToString() {
		TravelFormInfoResp travelForm = new TravelFormInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, travelForm.toString());
	}

}
