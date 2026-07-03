package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetConnectivityFormInfoRespTest {

	@Test
	void testDefaultConstructor() {
		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();

		assertEquals(0L, resp.getFormNo());
		assertEquals(0L, resp.getFormId());
		assertNull(resp.getFormName());
		assertEquals(0L, resp.getrId());
		assertNull(resp.getFormTitle());
		assertEquals(0L, resp.getRouteId());
		assertNull(resp.getRouteName());
		assertNull(resp.getRequestType());
		assertNull(resp.getRequestTypeName());
		assertEquals(0L, resp.getInitiatedBy());
		assertNull(resp.getInitiatedByName());
		assertNull(resp.getInitiatedOn());
		assertEquals(0L, resp.getCurrentHolder());
		assertNull(resp.getFormStatus());
		assertNull(resp.getFormStatusName());
		assertNull(resp.getFinalizedOn());
		assertNull(resp.getResubmittedStatus());
		assertNull(resp.getUpdatedOn());
		assertNull(resp.getEmployeeName());
		assertEquals(0L, resp.getEmployeeId());
		assertNull(resp.getEmployeeEmail());
		assertNull(resp.getTitleType());
		assertNull(resp.getTitleTypeName());
		assertNull(resp.getPreviousTitleType());
		assertNull(resp.getPreviousTitleTypeName());
		assertNull(resp.getNewTitleType());
		assertNull(resp.getNewTitleTypeName());
		assertNull(resp.getPreviousLocation());
		assertNull(resp.getOtherTitle());
		assertNull(resp.getSystemAccess());
		assertNull(resp.getSystemAccessName());
		assertNull(resp.getAdditionalAccess());
		assertNull(resp.getAdditionalAccessName());
		assertNull(resp.getHomeroomProgram());
		assertNull(resp.getRationale());
	}

	@Test
	void testParameterizedConstructor() {
		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp(1L, 101L, "Connectivity Form", "TYPE",
				"ABBR", 10L, "Form Title", 20L, "Route", "REQ", "Request Type", 1001L, "John Doe", "2026-05-19", 2002L,
				"OPEN", "Open Status", "2026-05-20", "YES", "2026-05-21", "Employee Name", 3003L, "emp@test.com", "OLD",
				"Old", "PREV", "Previous", "NEW", "New", "Kolkata", "Other", "SYS", "System", "ADD", "Additional",
				"Program A", "Reason", 0, 0);

		assertEquals(1L, resp.getFormNo());
		assertEquals(101L, resp.getFormId());
		assertEquals("Connectivity Form", resp.getFormName());
		assertEquals("TYPE", resp.getFormType());
		assertEquals("ABBR", resp.getFormAbbrev());
		assertEquals(10L, resp.getrId());
		assertEquals("Form Title", resp.getFormTitle());
		assertEquals(20L, resp.getRouteId());
		assertEquals("Route", resp.getRouteName());
		assertEquals("REQ", resp.getRequestType());
		assertEquals("Request Type", resp.getRequestTypeName());
		assertEquals(1001L, resp.getInitiatedBy());
		assertEquals("John Doe", resp.getInitiatedByName());
		assertEquals("2026-05-19", resp.getInitiatedOn());
		assertEquals(2002L, resp.getCurrentHolder());
		assertEquals("OPEN", resp.getFormStatus());
		assertEquals("Open Status", resp.getFormStatusName());
		assertEquals("2026-05-20", resp.getFinalizedOn());
		assertEquals("YES", resp.getResubmittedStatus());
		assertEquals("2026-05-21", resp.getUpdatedOn());
		assertEquals("Employee Name", resp.getEmployeeName());
		assertEquals(3003L, resp.getEmployeeId());
		assertEquals("emp@test.com", resp.getEmployeeEmail());
		assertEquals("OLD", resp.getTitleType());
		assertEquals("Old", resp.getTitleTypeName());
		assertEquals("PREV", resp.getPreviousTitleType());
		assertEquals("Previous", resp.getPreviousTitleTypeName());
		assertEquals("NEW", resp.getNewTitleType());
		assertEquals("New", resp.getNewTitleTypeName());
		assertEquals("Kolkata", resp.getPreviousLocation());
		assertEquals("Other", resp.getOtherTitle());
		assertEquals("SYS", resp.getSystemAccess());
		assertEquals("System", resp.getSystemAccessName());
		assertEquals("ADD", resp.getAdditionalAccess());
		assertEquals("Additional", resp.getAdditionalAccessName());
		assertEquals("Program A", resp.getHomeroomProgram());
		assertEquals("Reason", resp.getRationale());
	}

	@Test
	void testGettersAndSetters() {
		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();

		resp.setFormNo(11L);
		resp.setFormId(22L);
		resp.setFormName("Test Form");
		resp.setFormType("TYPE");
		resp.setFormAbbrev("ABBR");
		resp.setrId(33L);
		resp.setFormTitle("Title");
		resp.setRouteId(44L);
		resp.setRouteName("Route Name");
		resp.setRequestType("REQ");
		resp.setRequestTypeName("Request Name");
		resp.setInitiatedBy(55L);
		resp.setInitiatedByName("Initiator");
		resp.setInitiatedOn("2026-05-19");
		resp.setCurrentHolder(66L);
		resp.setFormStatus("ACTIVE");
		resp.setFormStatusName("Active");
		resp.setFinalizedOn("2026-05-20");
		resp.setResubmittedStatus("NO");
		resp.setUpdatedOn("2026-05-21");
		resp.setEmployeeName("Emp Name");
		resp.setEmployeeId(77L);
		resp.setEmployeeEmail("emp@test.com");
		resp.setTitleType("TITLE");
		resp.setTitleTypeName("Title Name");
		resp.setPreviousTitleType("PREV");
		resp.setPreviousTitleTypeName("Previous");
		resp.setNewTitleType("NEW");
		resp.setNewTitleTypeName("New");
		resp.setPreviousLocation("Delhi");
		resp.setOtherTitle("Other");
		resp.setSystemAccess("SYS");
		resp.setSystemAccessName("System");
		resp.setAdditionalAccess("ADD");
		resp.setAdditionalAccessName("Additional");
		resp.setHomeroomProgram("Program");
		resp.setRationale("Reason");

		assertEquals(11L, resp.getFormNo());
		assertEquals(22L, resp.getFormId());
		assertEquals("Test Form", resp.getFormName());
		assertEquals("TYPE", resp.getFormType());
		assertEquals("ABBR", resp.getFormAbbrev());
		assertEquals(33L, resp.getrId());
		assertEquals("Title", resp.getFormTitle());
		assertEquals(44L, resp.getRouteId());
		assertEquals("Route Name", resp.getRouteName());
		assertEquals("REQ", resp.getRequestType());
		assertEquals("Request Name", resp.getRequestTypeName());
		assertEquals(55L, resp.getInitiatedBy());
		assertEquals("Initiator", resp.getInitiatedByName());
		assertEquals("2026-05-19", resp.getInitiatedOn());
		assertEquals(66L, resp.getCurrentHolder());
		assertEquals("ACTIVE", resp.getFormStatus());
		assertEquals("Active", resp.getFormStatusName());
		assertEquals("2026-05-20", resp.getFinalizedOn());
		assertEquals("NO", resp.getResubmittedStatus());
		assertEquals("2026-05-21", resp.getUpdatedOn());
		assertEquals("Emp Name", resp.getEmployeeName());
		assertEquals(77L, resp.getEmployeeId());
		assertEquals("emp@test.com", resp.getEmployeeEmail());
		assertEquals("TITLE", resp.getTitleType());
		assertEquals("Title Name", resp.getTitleTypeName());
		assertEquals("PREV", resp.getPreviousTitleType());
		assertEquals("Previous", resp.getPreviousTitleTypeName());
		assertEquals("NEW", resp.getNewTitleType());
		assertEquals("New", resp.getNewTitleTypeName());
		assertEquals("Delhi", resp.getPreviousLocation());
		assertEquals("Other", resp.getOtherTitle());
		assertEquals("SYS", resp.getSystemAccess());
		assertEquals("System", resp.getSystemAccessName());
		assertEquals("ADD", resp.getAdditionalAccess());
		assertEquals("Additional", resp.getAdditionalAccessName());
		assertEquals("Program", resp.getHomeroomProgram());
		assertEquals("Reason", resp.getRationale());
	}

	@Test
	void testToString() {
		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("GetConnectivityFormInfoResp"));
	}
}