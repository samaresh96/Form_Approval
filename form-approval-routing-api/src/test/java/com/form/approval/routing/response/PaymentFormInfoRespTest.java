package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class PaymentFormInfoRespTest {

	private PaymentFormInfoResp paymentForm;

	@Before
	public void setUp() {
		paymentForm = new PaymentFormInfoResp();
	}

	@Test
	public void testSettersAndGetters() {
		PaymentFormInfoResp paymentForm = new PaymentFormInfoResp();
		paymentForm.setFormNo(1L);
		paymentForm.setFormId(2L);
		paymentForm.setFormTitle("Payment Request");
		paymentForm.setRationale("Vendor Payment");
		paymentForm.setRecommendation("Approved");
		paymentForm.setRouteId(3L);
		paymentForm.setOrganisedBy(4L);
		paymentForm.setLocationId(101);
		paymentForm.setResolutionType("AUTO");
		paymentForm.setInitiatedBy(5L);
		paymentForm.setInitiatedByName("Alice");
		paymentForm.setInitiatedOn("2025-01-01");
		paymentForm.setCurrentHolder(6L);
		paymentForm.setFormStatus("PENDING");
		paymentForm.setFundStatus("AVAILABLE");
		paymentForm.setResubmittedStatus("NO");
		paymentForm.setUpdatedOn("2025-01-02");

		assertEquals(1L, paymentForm.getFormNo());
		assertEquals(2L, paymentForm.getFormId());
		assertEquals("Payment Request", paymentForm.getFormTitle());
		assertEquals("Vendor Payment", paymentForm.getRationale());
		assertEquals("Approved", paymentForm.getRecommendation());
		assertEquals(3L, paymentForm.getRouteId());
		assertEquals(4L, paymentForm.getOrganisedBy());
		assertEquals(101, paymentForm.getLocationId());
		assertEquals("AUTO", paymentForm.getResolutionType());
		assertEquals(5L, paymentForm.getInitiatedBy());
		assertEquals("Alice", paymentForm.getInitiatedByName());
		assertEquals("2025-01-01", paymentForm.getInitiatedOn());
		assertEquals(6L, paymentForm.getCurrentHolder());
		assertEquals("PENDING", paymentForm.getFormStatus());
		assertEquals("AVAILABLE", paymentForm.getFundStatus());
		assertEquals("NO", paymentForm.getResubmittedStatus());
		assertEquals("2025-01-02", paymentForm.getUpdatedOn());
	}

	@Test
	public void testParameterizedConstructor() {
		PaymentFormInfoResp paymentForm = new PaymentFormInfoResp(10L, 20L, "Business Payment", "Client Invoice",
				"Recommended", 30L, 40L, 201, "MANUAL", 50L, "Bob", "2025-02-01", 60L, "APPROVED", "ALLOCATED", "YES",
				"2025-02-02");

		assertEquals(10L, paymentForm.getFormNo());
		assertEquals(20L, paymentForm.getFormId());
		assertEquals("Business Payment", paymentForm.getFormTitle());
		assertEquals("Client Invoice", paymentForm.getRationale());
		assertEquals("Recommended", paymentForm.getRecommendation());
		assertEquals(30L, paymentForm.getRouteId());
		assertEquals(40L, paymentForm.getOrganisedBy());
		assertEquals(201, paymentForm.getLocationId());
		assertEquals("MANUAL", paymentForm.getResolutionType());
		assertEquals(50L, paymentForm.getInitiatedBy());
		assertEquals("Bob", paymentForm.getInitiatedByName());
		assertEquals("2025-02-01", paymentForm.getInitiatedOn());
		assertEquals(60L, paymentForm.getCurrentHolder());
		assertEquals("APPROVED", paymentForm.getFormStatus());
		assertEquals("ALLOCATED", paymentForm.getFundStatus());
		assertEquals("YES", paymentForm.getResubmittedStatus());
		assertEquals("2025-02-02", paymentForm.getUpdatedOn());
	}

	@Test
	void testToString() {
		PaymentFormInfoResp paymentForm = new PaymentFormInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, paymentForm.toString());
	}

}
