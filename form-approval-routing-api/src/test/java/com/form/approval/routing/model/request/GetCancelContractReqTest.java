package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetCancelContractReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetCancelContractReq req = new GetCancelContractReq();

		req.setFormNo(100L);
		req.setFormId(200L);
		req.setLoggedInUserId("user123");

		assertEquals(100L, req.getFormNo());
		assertEquals(200L, req.getFormId());
		assertEquals("user123", req.getLoggedInUserId());
	}

	@Test
	public void testParameterizedConstructor() {
		GetCancelContractReq req = new GetCancelContractReq(300L, 400L, "adminUser");

		assertEquals(300L, req.getFormNo());
		assertEquals(400L, req.getFormId());
		assertEquals("adminUser", req.getLoggedInUserId());
	}

	@Test
	void testToString() {
		GetCancelContractReq req = new GetCancelContractReq();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, req.toString());
	}

}
