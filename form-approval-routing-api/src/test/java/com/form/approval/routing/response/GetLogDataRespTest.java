package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetLogDataRespTest {

	private GetLogDataResp getLogDataResp;

	@Before
	public void setUp() {
		getLogDataResp = new GetLogDataResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getLogDataResp);
	}

	@Test
	public void testParameterizedConstructor() {
		GetLogDataResp resp = new GetLogDataResp(true, "Operation successful");

		assertTrue(resp.isSuccess());
		assertEquals("Operation successful", resp.getMessage());
	}

	@Test
	public void testGettersAndSetters() {
		GetLogDataResp getLogDataResp = new GetLogDataResp(true, "Operation successful");
		getLogDataResp.setSuccess(false);
		getLogDataResp.setMessage("Operation failed");

		assertFalse(getLogDataResp.isSuccess());
		assertEquals("Operation failed", getLogDataResp.getMessage());
	}

	@Test
	void testToString() {
		GetLogDataResp getLogDataResp = new GetLogDataResp(true, "Operation successful");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, getLogDataResp.toString());
	}

}
