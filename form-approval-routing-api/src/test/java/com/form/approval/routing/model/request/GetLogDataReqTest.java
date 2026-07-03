package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest
class GetLogDataReqTest {

	private GetLogDataReq getLogDataReq;

	@Before
	public void setUp() {
		getLogDataReq = new GetLogDataReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getLogDataReq);
	}

	@Test
	public void testParameterizedConstructor() {
		GetLogDataReq req = new GetLogDataReq("saveUser", "NullPointerException", "2026-01-16 10:30:00", "SERVICE");

		assertEquals("saveUser", req.getFunctionName());
		assertEquals("NullPointerException", req.getError());
		assertEquals("2026-01-16 10:30:00", req.getDateTime());
		assertEquals("SERVICE", req.getErrorFrom());
	}

	@Test
	public void testGettersAndSetters() {

		GetLogDataReq getLogDataReq = new GetLogDataReq("saveUser", "NullPointerException", "2026-01-16 10:30:00",
				"SERVICE");
		getLogDataReq.setFunctionName("updateUser");
		getLogDataReq.setError("SQLException");
		getLogDataReq.setDateTime("2026-01-16 11:00:00");
		getLogDataReq.setErrorFrom("DAO");

		assertEquals("updateUser", getLogDataReq.getFunctionName());
		assertEquals("SQLException", getLogDataReq.getError());
		assertEquals("2026-01-16 11:00:00", getLogDataReq.getDateTime());
		assertEquals("DAO", getLogDataReq.getErrorFrom());
	}

	@Test
	void testToString() {
		GetLogDataReq req = new GetLogDataReq("saveUser", "NullPointerException", "2026-01-16 10:30:00", "SERVICE");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
