package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class UpdateConnectivityFormReqTest {

	@Test
	void testNoArgsConstructor() {
		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();
		assertNotNull(req);
	}

	@Test
	void testSettersAndGetters() {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		req.setIndicator("IND");
		req.setFormNumber(1001L);
		req.setFormId(2002L);
		req.setFormTitle("Test Form");
		req.setRouteId(3003L);
		req.setRequestType("NEW");
		req.setEmployeeName("John Doe");
		req.setEmployeeId(4004L);
		req.setEmployeeEmail("john@test.com");
		req.setInitiatedBy(5005L);
		req.setFormStatus("PENDING");
		req.setTitleType("TYPE1");
		req.setPreviousTitleType("OLD");
		req.setNewTitleType("NEW");
		req.setPreviousLocation("LOC1");
		req.setOtherTitle("OTHER");
		req.setSystemAccess("YES");
		req.setAdditionalAccess("NO");
		req.setHomeroomprogram("HR");
		req.setRationale("Reason");
		req.setLoggedInUserId("user1");

		List<EmployeeLocationDetailReq> empList = new ArrayList<>();
		List<NurseAccessReq> nurseList = new ArrayList<>();
		List<ClerkAccessReq> clerkList = new ArrayList<>();
		List<AdditionalAccessReq> addList = new ArrayList<>();

		req.setEmployeeLocationDetailList(empList);
		req.setNurseAccessList(nurseList);
		req.setClerkAccessList(clerkList);
		req.setAdditionalAccessList(addList);

		assertEquals("IND", req.getIndicator());
		assertEquals(1001L, req.getFormNumber());
		assertEquals(2002L, req.getFormId());
		assertEquals("Test Form", req.getFormTitle());
		assertEquals("John Doe", req.getEmployeeName());
		assertEquals("john@test.com", req.getEmployeeEmail());
		assertEquals("PENDING", req.getFormStatus());
		assertEquals("user1", req.getLoggedInUserId());

		assertEquals(empList, req.getEmployeeLocationDetailList());
		assertEquals(nurseList, req.getNurseAccessList());
		assertEquals(clerkList, req.getClerkAccessList());
		assertEquals(addList, req.getAdditionalAccessList());
	}

	@Test
	void testAllArgsConstructor() {

		List<EmployeeLocationDetailReq> empList = new ArrayList<>();
		List<NurseAccessReq> nurseList = new ArrayList<>();
		List<ClerkAccessReq> clerkList = new ArrayList<>();
		List<AdditionalAccessReq> addList = new ArrayList<>();

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq("IND", 1001L, 2002L, "Test Form", 3003L, "NEW",
				"John Doe", 4004L, "john@test.com", 5005L, "PENDING", "TYPE1", "OLD", "NEW", "LOC1", "OTHER", "YES",
				"NO", "HR", "Reason", empList, nurseList, clerkList, addList, "user1", 0, 0);

		assertEquals("IND", req.getIndicator());
		assertEquals(1001L, req.getFormNumber());
		assertEquals(2002L, req.getFormId());
		assertEquals("Test Form", req.getFormTitle());
		assertEquals(3003L, req.getRouteId());
		assertEquals("John Doe", req.getEmployeeName());
		assertEquals("PENDING", req.getFormStatus());
		assertEquals("user1", req.getLoggedInUserId());
	}

	@Test
	void testToString() {
		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		req.setIndicator("IND");
		req.setFormNumber(1001L);
		req.setFormId(2002L);
		req.setFormTitle("Test Form");
		req.setRouteId(3003L);
		req.setEmployeeName("John Doe");

		String result = req.toString();

		assertNotNull(result);
		assertTrue(result.contains("indicator=IND"));
		assertTrue(result.contains("formNumber=1001"));
		assertTrue(result.contains("formId=2002"));
		assertTrue(result.contains("formTitle=Test Form"));
		assertTrue(result.contains("employeeName=John Doe"));
	}
}