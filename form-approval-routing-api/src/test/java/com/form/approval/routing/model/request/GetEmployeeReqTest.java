package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetEmployeeReqTest {

	private GetEmployeeReq getEmployeeReq;

	@Before
	public void setUp() {
		getEmployeeReq = new GetEmployeeReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getEmployeeReq);
	}

	@Test
	public void testParameterizedConstructor() {
		GetEmployeeReq req = new GetEmployeeReq("John Doe");

		assertEquals("John Doe", req.getSearch());
	}

	@Test
	public void testGetterAndSetter() {

		GetEmployeeReq getEmployeeReq = new GetEmployeeReq("John Doe");
		getEmployeeReq.setSearch("Jane Smith");

		assertEquals("Jane Smith", getEmployeeReq.getSearch());
	}

	@Test
	void testToString() {
		GetEmployeeReq getEmployeeReq = new GetEmployeeReq("John Doe");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, getEmployeeReq.toString());
	}

}
