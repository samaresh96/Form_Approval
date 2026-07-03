package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PersonalFormResponseTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {

		PersonalFormResponse response = new PersonalFormResponse();

		response.setIndicator("I");
		response.setFormNo(123L);
		response.setFormId(456L);
		response.setRouteNo(1L);
		response.setFormTitle("Test Form");
		response.setPdfHeader("PDF Header");
		response.setFormAbbrev("FA");
		response.setRationale("Test Rationale");
		response.setRecommendation("Test Recommendation");
		response.setRouteId(101L);
		response.setRouteName("route");
		response.setOrganisedBy(111L);
		response.setOrganisedByName("test");
		response.setLocationId(5);
		response.setLocationName("locationName");
		response.setResolutionType("ResType");
		response.setResolutionTypeName("ResTypeName");
		response.setpFormType("PType");
		response.setpFormTypeName("test");
		response.setActionItem("Action");
		response.setActionItemName("ActionName");
		response.setEmpName("John Doe");
		response.setEmpId("EMP123");
		response.setEmpIitle("Title");
		response.setEmpPositionNo("Pos123");
		response.setEmpAddr("Address");
		response.setpFormMonth(2);
		response.setpFormStep("Step1");
		response.setpFormStepName("Step Name");
		response.setOldAccNo("OldAcc");
		response.setNewAccNo("NewAcc");
		response.setOldUpc("OldUPC");
		response.setNewUpc("NewUPC");
		response.setSalary("5000");
		response.setLongevity("2 years");
		response.setOldLocation("OldLoc");
		response.setNewLocation("NewLoc");
		response.setPayLocation("PayLoc");
		response.setJobCode("JC123");
		response.setEffectiveDt("2026-01-01");
		response.setInitiatedBy(1001L);
		response.setInitiatedByName("Initiator");
		response.setIntitiatedOn("2026-05-25");
		response.setCurrentHolder(1L);
		response.setFormStatus("Open");
		response.setFormStatusName("test");
		response.setFundStatus("test");
		response.setResubmittedStatus("test");
		response.setUpdatedOn("2026-05-25");
		response.setApprovedComment("Approved");
		response.setLoggedInUserId("USER123");

		assertEquals("I", response.getIndicator());
		assertEquals(123L, response.getFormNo());
		assertEquals(456L, response.getFormId());
		assertEquals(1L, response.getRouteNo());
		assertEquals("Test Form", response.getFormTitle());
		assertEquals("PDF Header", response.getPdfHeader());
		assertEquals("FA", response.getFormAbbrev());
		assertEquals("Test Rationale", response.getRationale());
		assertEquals("Test Recommendation", response.getRecommendation());
		assertEquals(101L, response.getRouteId());
		assertEquals("route", response.getRouteName());
		assertEquals(111L, response.getOrganisedBy());
		assertEquals("test", response.getOrganisedByName());
		assertEquals(5, response.getLocationId());
		assertEquals("locationName", response.getLocationName());
		assertEquals("ResType", response.getResolutionType());
		assertEquals("ResTypeName", response.getResolutionTypeName());
		assertEquals("PType", response.getpFormType());
		assertEquals("test", response.getpFormTypeName());
		assertEquals("Action", response.getActionItem());
		assertEquals("ActionName", response.getActionItemName());
		assertEquals("John Doe", response.getEmpName());
		assertEquals("EMP123", response.getEmpId());
		assertEquals("Title", response.getEmpIitle());
		assertEquals("Pos123", response.getEmpPositionNo());
		assertEquals("Address", response.getEmpAddr());
		assertEquals(2, response.getpFormMonth());
		assertEquals("Step1", response.getpFormStep());
		assertEquals("Step Name", response.getpFormStepName());
		assertEquals("OldAcc", response.getOldAccNo());
		assertEquals("NewAcc", response.getNewAccNo());
		assertEquals("OldUPC", response.getOldUpc());
		assertEquals("NewUPC", response.getNewUpc());
		assertEquals("5000", response.getSalary());
		assertEquals("2 years", response.getLongevity());
		assertEquals("OldLoc", response.getOldLocation());
		assertEquals("NewLoc", response.getNewLocation());
		assertEquals("PayLoc", response.getPayLocation());
		assertEquals("JC123", response.getJobCode());
		assertEquals("2026-01-01", response.getEffectiveDt());
		assertEquals(1001L, response.getInitiatedBy());
		assertEquals("Initiator", response.getInitiatedByName());
		assertEquals("2026-05-25", response.getIntitiatedOn());
		assertEquals(1L, response.getCurrentHolder());
		assertEquals("Open", response.getFormStatus());
		assertEquals("test", response.getFormStatusName());
		assertEquals("test", response.getFundStatus());
		assertEquals("test", response.getResubmittedStatus());
		assertEquals("2026-05-25", response.getUpdatedOn());
		assertEquals("Approved", response.getApprovedComment());
		assertEquals("USER123", response.getLoggedInUserId());
	}

	@Test
	void testAllArgsConstructor() {

		PersonalFormResponse response = new PersonalFormResponse(123L, 456L, 789L, "Test Form", "PDF Header", "FA",
				"Test Rationale", "Test Recommendation", 101L, "Route A", 111L, "Organizer", 5, "Location X", "ResType",
				"ResTypeName", "PType", "PTypeName", "Action", "ActionName", "John Doe", "EMP123", "Title", "Pos123",
				"Address", 2, "Step1", "Step Name", "OldAcc", "NewAcc", "OldUPC", "NewUPC", "5000", "2 years", "OldLoc",
				"NewLoc", "PayLoc", "JC123", "2026-01-01", 1001L, "Initiator", "2026-01-20", 2002L, "Open", "OpenName",
				"Funded", "No", "2026-02-01", "Approved");

		assertEquals(123L, response.getFormNo());
		assertEquals("Test Form", response.getFormTitle());
		assertEquals("PDF Header", response.getPdfHeader());
		assertEquals("FA", response.getFormAbbrev());
		assertEquals("John Doe", response.getEmpName());
		assertEquals("Approved", response.getApprovedComment());
		assertEquals("Organizer", response.getOrganisedByName());
	}

	@Test
	void testToStringContainsKeyFields() {

		PersonalFormResponse response = new PersonalFormResponse();

		response.setFormNo(123L);
		response.setFormTitle("Test Form");
		response.setEmpName("John Doe");

		String result = response.toString();

		assertNotNull(result);
		assertTrue(result.contains("formNo=123"));
		assertTrue(result.contains("formTitle=Test Form"));
		assertTrue(result.contains("empName=John Doe"));
	}
}