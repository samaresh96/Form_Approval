package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetEmployeeInfoRespTest {

	private GetEmployeeInfoResp getEmployeeInfoResp;

	@Before
	public void setUp() {
		getEmployeeInfoResp = new GetEmployeeInfoResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getEmployeeInfoResp);
	}

	@Test
	public void testParameterizedConstructor() {
		List<EmployeeResp> employees = new ArrayList<>();
		employees.add(new EmployeeResp(1L, "John Doe"));
		employees.add(new EmployeeResp(2L, "Jane Smith"));

		GetEmployeeInfoResp resp = new GetEmployeeInfoResp(true, "Success", employees);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals(2, resp.getEmployeeList().size());
		assertEquals("John Doe", resp.getEmployeeList().get(0).getEmployeeName());
	}

	@Test
	public void testGettersAndSetters() {
		List<EmployeeResp> employees = new ArrayList<>();
		GetEmployeeInfoResp getEmployeeInfoResp = new GetEmployeeInfoResp();
		employees.add(new EmployeeResp(3L, "Alice"));
		getEmployeeInfoResp.setEmployeeList(employees);
		getEmployeeInfoResp.setSuccess(false);
		getEmployeeInfoResp.setMessage("Failed");

		assertFalse(getEmployeeInfoResp.isSuccess());
		assertEquals("Failed", getEmployeeInfoResp.getMessage());
		assertEquals(1, getEmployeeInfoResp.getEmployeeList().size());
		assertEquals("Alice", getEmployeeInfoResp.getEmployeeList().get(0).getEmployeeName());
	}

	@Test
	void testToString() {
		GetEmployeeInfoResp resp = new GetEmployeeInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
