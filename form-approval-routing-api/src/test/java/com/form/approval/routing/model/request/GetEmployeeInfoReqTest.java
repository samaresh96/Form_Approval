package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetEmployeeInfoReqTest {

	@Test
	public void testDefaultConstructorAndSetterGetter() {
		GetEmployeeInfoReq req = new GetEmployeeInfoReq();

		req.setEmployeeId(10L);

		assertEquals(10L, req.getEmployeeId());
	}

	@Test
	public void testParameterizedConstructor() {
		GetEmployeeInfoReq req = new GetEmployeeInfoReq(20L);

		assertEquals(20L, req.getEmployeeId());
	}

	@Test
	void testToString() {
		GetEmployeeInfoReq resp = new GetEmployeeInfoReq();

		String expected = "ActionFormDetailsFinalResp{"
				+ "success=true, message='OK', accessedOn='2026-01-22', count=1, "
				+ "actionFormDetailsList=[], configList={}}";

		assertEquals(expected, resp.toString());
	}

}
