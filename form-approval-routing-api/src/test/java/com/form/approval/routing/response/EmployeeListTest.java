package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmployeeListTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		EmployeeList emp = new EmployeeList();

		emp.setEmployeeId(1L);
		emp.setFirstName("John");
		emp.setLastName("Doe");
		emp.setPosition("Developer");

		assertEquals(1L, emp.getEmployeeId());
		assertEquals("John", emp.getFirstName());
		assertEquals("Doe", emp.getLastName());
		assertEquals("Developer", emp.getPosition());
	}

	@Test
	public void testParameterizedConstructor() {
		EmployeeList emp = new EmployeeList(2L, "Jane", "Smith", "Manager", "", false, false, "");

		assertEquals(2L, emp.getEmployeeId());
		assertEquals("Jane", emp.getFirstName());
		assertEquals("Smith", emp.getLastName());
		assertEquals("Manager", emp.getPosition());
	}

	@Test
	void testToString() {
		EmployeeList resp = new EmployeeList();

		String expected = "ActionFormDetailsFinalResp{"
				+ "success=true, message='OK', accessedOn='2026-01-22', count=1, "
				+ "actionFormDetailsList=[], configList={}}";

		assertEquals(expected, resp.toString());
	}

}
