package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransportStatusReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		TransportStatusReq req = new TransportStatusReq();

		req.setFormNo(101L);
		req.setFormId(202L);
		req.setLoggedInUserId("user1");
		req.setFundStatus("APPROVED");
		req.setComment("Test comment");
		req.setIndicator("ACTIVE");

		assertEquals(101L, req.getFormNo());
		assertEquals(202L, req.getFormId());
		assertEquals("user1", req.getLoggedInUserId());
		assertEquals("APPROVED", req.getFundStatus());
		assertEquals("Test comment", req.getComment());
		assertEquals("ACTIVE", req.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		TransportStatusReq req = new TransportStatusReq(303L, 404L, "adminUser", "PENDING", "Constructor test",
				"INACTIVE", null, false, 0, 0, 0, null);

		assertEquals(303L, req.getFormNo());
		assertEquals(404L, req.getFormId());
		assertEquals("adminUser", req.getLoggedInUserId());
		assertEquals("PENDING", req.getFundStatus());
		assertEquals("Constructor test", req.getComment());
		assertEquals("INACTIVE", req.getIndicator());
	}

	@Test
	void testToString() {
		TransportStatusReq req = new TransportStatusReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
