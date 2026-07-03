package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmployeeRespTest {

	private EmployeeResp employeeResp;

	@Before
	public void setUp() {
		employeeResp = new EmployeeResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(employeeResp);
	}

	@Test
	public void testParameterizedConstructor() {
		EmployeeResp resp = new EmployeeResp(1001L, "John Doe");

		assertEquals(1001L, resp.getEmployeeId());
		assertEquals("John Doe", resp.getEmployeeName());
	}

	@Test
	public void testGettersAndSetters() {
		EmployeeResp employeeResp = new EmployeeResp(1001L, "John Doe");
		employeeResp.setEmployeeId(2002L);
		employeeResp.setEmployeeName("Jane Smith");

		assertEquals(2002L, employeeResp.getEmployeeId());
		assertEquals("Jane Smith", employeeResp.getEmployeeName());
	}

	@Test
	void testToString() {
		EmployeeResp employeeResp = new EmployeeResp(1001L, "John Doe");
		String expectedString = "EmployeeResp [employeeId=  employeeId , employeeName= employeeName ]";
		assertEquals(expectedString, employeeResp.toString());
	}

}
