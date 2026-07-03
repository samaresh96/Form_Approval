package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class ActionFormDataTest {

	@Test
	void testActionFormData_allFields() {

		ActionFormData data = new ActionFormData();

		data.setCompensationType("Hourly");
		data.setLastName("Doe");
		data.setFirstName("John");
		data.setEmployeeId("E123");
		data.setPostition("Developer");
		data.setLocation("Kolkata");
		data.setEffectiveDate("2026-01-01");
		data.setEndDate("2026-12-31");
		data.setHour("40");
		data.setHourlyCompensation("100");
		data.setTotalCompenstation("4000");
		data.setAccountNumber("ACC123");
		data.setProgram("IT");
		data.setActionFormId(10L);
		data.setActionForm("FORM1");
		data.setSubmitterName("Admin");
		data.setId(99L);

		assertEquals("Hourly", data.getCompensationType());
		assertEquals("Doe", data.getLastName());
		assertEquals("John", data.getFirstName());
		assertEquals("E123", data.getEmployeeId());
		assertEquals("Developer", data.getPostition());
		assertEquals("Kolkata", data.getLocation());
		assertEquals("2026-01-01", data.getEffectiveDate());
		assertEquals("2026-12-31", data.getEndDate());
		assertEquals("40", data.getHour());
		assertEquals("100", data.getHourlyCompensation());
		assertEquals("4000", data.getTotalCompenstation());
		assertEquals("ACC123", data.getAccountNumber());
		assertEquals("IT", data.getProgram());
		assertEquals(10L, data.getActionFormId());
		assertEquals("FORM1", data.getActionForm());
		assertEquals("Admin", data.getSubmitterName());
		assertEquals(99L, data.getId());
	}

	@Test
	void testActionFormData_constructor() {

		ActionFormData data = new ActionFormData("Salary", "Doe", "John", "E123", "Dev", "Kolkata", "2026-01-01",
				"2026-12-31", "40", "100", "4000", "ACC123", "IT", 10L, "FORM1", "Admin", 99L);

		assertEquals("Salary", data.getCompensationType());
		assertEquals("Doe", data.getLastName());
		assertEquals("John", data.getFirstName());
		assertEquals("E123", data.getEmployeeId());
		assertEquals("Dev", data.getPostition());
		assertEquals("Kolkata", data.getLocation());
		assertEquals("2026-01-01", data.getEffectiveDate());
		assertEquals("2026-12-31", data.getEndDate());
		assertEquals("40", data.getHour());
		assertEquals("100", data.getHourlyCompensation());
		assertEquals("4000", data.getTotalCompenstation());
		assertEquals("ACC123", data.getAccountNumber());
		assertEquals("IT", data.getProgram());
		assertEquals(10L, data.getActionFormId());
		assertEquals("FORM1", data.getActionForm());
		assertEquals("Admin", data.getSubmitterName());
		assertEquals(99L, data.getId());
	}

	@Test
	void testActionFormData_toString() {

		ActionFormData data = new ActionFormData();
		data.setFirstName("John");

		String result = data.toString();

		assertNotNull(result);
		assertTrue(result.contains("John"));
		assertTrue(result.contains("ActionFormData"));
	}

}
