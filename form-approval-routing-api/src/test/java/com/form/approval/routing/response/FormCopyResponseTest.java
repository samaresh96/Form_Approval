package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FormCopyResponseTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		FormCopyResponse resp = new FormCopyResponse();

		resp.setFormNo(101L);
		resp.setFormType("TYPE_A");

		assertEquals(101L, resp.getFormNo());
		assertEquals("TYPE_A", resp.getFormType());
	}

	@Test
	public void testParameterizedConstructor() {
		FormCopyResponse resp = new FormCopyResponse(202L, "TYPE_B");

		assertEquals(202L, resp.getFormNo());
		assertEquals("TYPE_B", resp.getFormType());
	}

	@Test
	void testToString() {
		FormCopyResponse resp = new FormCopyResponse();

		String expected = "ActionFormDetailsFinalResp{"
				+ "success=true, message='OK', accessedOn='2026-01-22', count=1, "
				+ "actionFormDetailsList=[], configList={}}";

		assertEquals(expected, resp.toString());
	}

}
