package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetPurchasingFormRespTest {

	private GetPurchasingFormResp formResp;

	@Before
	public void setUp() {
		formResp = new GetPurchasingFormResp();
	}

	@Test
	public void testSettersAndGetters() {
		GetPurchasingFormResp formResp = new GetPurchasingFormResp();
		formResp.setFormNo(1L);
		formResp.setFormId(2L);
		formResp.setFormTitle("Purchase Request");
		formResp.setRationale("Office Supplies");
		formResp.setRecommendation("Approved");
		formResp.setRouteId(3L);
		formResp.setOrganisedBy(4L);
		formResp.setLocationId(101);
		formResp.setResolutionType("AUTO");
		formResp.setInitiatedBy(5);
		formResp.setInitiatedByName("Alice");
		formResp.setIntitiatedOn("2025-01-01");
		formResp.setCurrentHolder(6);
		formResp.setFormStatus("PENDING");
		formResp.setFundStatus("AVAILABLE");
		formResp.setResubmittedStatus("NO");
		formResp.setUpdatedOn("2025-01-02");

		assertEquals(1L, formResp.getFormNo());
		assertEquals(2L, formResp.getFormId());
		assertEquals("Purchase Request", formResp.getFormTitle());
		assertEquals("Office Supplies", formResp.getRationale());
		assertEquals("Approved", formResp.getRecommendation());
		assertEquals(3L, formResp.getRouteId());
		assertEquals(4L, formResp.getOrganisedBy());
		assertEquals(101, formResp.getLocationId());
		assertEquals("AUTO", formResp.getResolutionType());
		assertEquals(5, formResp.getInitiatedBy());
		assertEquals("Alice", formResp.getInitiatedByName());
		assertEquals("2025-01-01", formResp.getIntitiatedOn());
		assertEquals(6, formResp.getCurrentHolder());
		assertEquals("PENDING", formResp.getFormStatus());
		assertEquals("AVAILABLE", formResp.getFundStatus());
		assertEquals("NO", formResp.getResubmittedStatus());
		assertEquals("2025-01-02", formResp.getUpdatedOn());
	}

	@Test
	public void testParameterizedConstructor() {
		GetPurchasingFormResp formResp = new GetPurchasingFormResp(10L, 20L, "Business Purchase", "Client Supplies",
				"Recommended", 30L, 40L, 201, "MANUAL", 50, "Bob", "2025-02-01", 60, "APPROVED", "ALLOCATED", "YES",
				"2025-02-02");

		assertEquals(10L, formResp.getFormNo());
		assertEquals(20L, formResp.getFormId());
		assertEquals("Business Purchase", formResp.getFormTitle());
		assertEquals("Client Supplies", formResp.getRationale());
		assertEquals("Recommended", formResp.getRecommendation());
		assertEquals(30L, formResp.getRouteId());
		assertEquals(40L, formResp.getOrganisedBy());
		assertEquals(201, formResp.getLocationId());
		assertEquals("MANUAL", formResp.getResolutionType());
		assertEquals(50, formResp.getInitiatedBy());
		assertEquals("Bob", formResp.getInitiatedByName());
		assertEquals("2025-02-01", formResp.getIntitiatedOn());
		assertEquals(60, formResp.getCurrentHolder());
		assertEquals("APPROVED", formResp.getFormStatus());
		assertEquals("ALLOCATED", formResp.getFundStatus());
		assertEquals("YES", formResp.getResubmittedStatus());
		assertEquals("2025-02-02", formResp.getUpdatedOn());
	}

	@Test
	void testToString() {
		GetPurchasingFormResp formResp = new GetPurchasingFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, formResp.toString());
	}
}
