package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DriverCountRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		DriverCountResp resp = new DriverCountResp();

		resp.setAllDriverCount(100L);
		resp.setActiveDriverCount(80L);

		assertEquals(100L, resp.getAllDriverCount());
		assertEquals(80L, resp.getActiveDriverCount());
	}

	@Test
	public void testParameterizedConstructor() {
		DriverCountResp resp = new DriverCountResp(200L, 150L);

		assertEquals(200L, resp.getAllDriverCount());
		assertEquals(150L, resp.getActiveDriverCount());
	}

	@Test
	void testToString() {
		DriverCountResp resp = new DriverCountResp();

		String expected = "ActionFormDetailsFinalResp{"
				+ "success=true, message='OK', accessedOn='2026-01-22', count=1, "
				+ "actionFormDetailsList=[], configList={}}";

		assertEquals(expected, resp.toString());
	}

}
