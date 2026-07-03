package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EmployeeLocationDetailReqTest {

	@Test
	void testNoArgsConstructor() {
		EmployeeLocationDetailReq req = new EmployeeLocationDetailReq();
		assertNotNull(req);
	}

	@Test
	void testSettersAndGetters() {

		EmployeeLocationDetailReq req = new EmployeeLocationDetailReq();

		req.setEmployeeLocationID(101L);
		req.setIndicator("IND");
		req.setLocationType("PRIMARY");

		assertEquals(101L, req.getEmployeeLocationID());
		assertEquals("IND", req.getIndicator());
		assertEquals("PRIMARY", req.getLocationType());
	}

	@Test
	void testAllArgsConstructor() {

		EmployeeLocationDetailReq req = new EmployeeLocationDetailReq(202L, "FLAG", "SECONDARY");

		assertEquals(202L, req.getEmployeeLocationID());
		assertEquals("FLAG", req.getIndicator());
		assertEquals("SECONDARY", req.getLocationType());
	}

	@Test
	void testToString() {

		EmployeeLocationDetailReq req = new EmployeeLocationDetailReq(303L, "X", "HOME");

		String result = req.toString();

		assertNotNull(result);
		assertTrue(result.contains("employeeLocationID=303"));
		assertTrue(result.contains("indicator=X"));
		assertTrue(result.contains("locationType=HOME"));
	}
}