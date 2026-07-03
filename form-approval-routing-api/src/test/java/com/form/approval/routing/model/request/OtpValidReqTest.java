package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OtpValidReqTest {

	private OtpValidReq otpValidReq;

	@Before
	public void setUp() {
		otpValidReq = new OtpValidReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(otpValidReq);
	}

	@Test
	public void testParameterizedConstructor() {
		OtpValidReq req = new OtpValidReq(1L, "OTP123");

		assertEquals(1L, req.getId());
		assertEquals("OTP123", req.getRegCode());
	}

	@Test
	public void testGettersAndSetters() {
		OtpValidReq otpValidReq = new OtpValidReq();
		otpValidReq.setId(10L);
		otpValidReq.setRegCode("OTP999");

		assertEquals(10L, otpValidReq.getId());
		assertEquals("OTP999", otpValidReq.getRegCode());
	}

	@Test
	void testToString() {
		OtpValidReq req = new OtpValidReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}
}
