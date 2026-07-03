package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ReportInfoReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ReportInfoReq req = new ReportInfoReq();

		req.setConfigKeys("KEY1,KEY2");
		req.setLookupType("REPORT_TYPE");

		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("REPORT_TYPE", req.getLookupType());
	}

	@Test
	public void testParameterizedConstructor() {
		ReportInfoReq req = new ReportInfoReq("KEY3", "LOOKUP_A", null);

		assertEquals("KEY3", req.getConfigKeys());
		assertEquals("LOOKUP_A", req.getLookupType());
	}

	@Test
	void testToString() {
		ReportInfoReq req = new ReportInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
