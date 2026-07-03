package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmployeeInfoRespTest {

	@Test
	public void testParameterizedConstructor() {
		List<EmployeeList> list = new ArrayList<>();
		EmployeeInfoResp resp = new EmployeeInfoResp(true, "Success", "2026-04-18", list);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-04-18", resp.getAccessedOn());
		assertEquals(list, resp.getEmmployeeList());
	}

	@Test
	public void testSettersAndGetters() {
		EmployeeInfoResp resp = new EmployeeInfoResp(false, null, null, null);

		List<EmployeeList> list = new ArrayList<>();
		resp.setSuccess(true);
		resp.setMessage("OK");
		resp.setAccessedOn("2026-04-18");
		resp.setEmmployeeList(list);

		assertTrue(resp.isSuccess());
		assertEquals("OK", resp.getMessage());
		assertEquals("2026-04-18", resp.getAccessedOn());
		assertEquals(list, resp.getEmmployeeList());
	}

	@Test
	void testToString() {
		EmployeeInfoResp resp = new EmployeeInfoResp(false, null, null, null);

		String expected = "ActionFormDetailsFinalResp{"
				+ "success=true, message='OK', accessedOn='2026-01-22', count=1, "
				+ "actionFormDetailsList=[], configList={}}";

		assertEquals(expected, resp.toString());
	}

}
