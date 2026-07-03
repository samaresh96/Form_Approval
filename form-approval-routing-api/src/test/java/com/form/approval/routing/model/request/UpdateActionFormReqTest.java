package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateActionFormReqTest {

	@Test
	public void testParameterizedConstructor() {
		UpdateActionFormReq req = new UpdateActionFormReq(3003L, 4004L, "adminUser", "INACTIVE", "PENDING",
				"Constructor test", null, false, 0, 0, 0, null);

		assertEquals(3003L, req.getFormNo());
		assertEquals(4004L, req.getFormId());
		assertEquals("adminUser", req.getLoggedInUserId());
		assertEquals("INACTIVE", req.getIndicator());
		assertEquals("PENDING", req.getFundStatus());
		assertEquals("Constructor test", req.getComment());
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		UpdateActionFormReq req = new UpdateActionFormReq();

		req.setFormNo(1001L);
		req.setFormId(2002L);
		req.setLoggedInUserId("user123");
		req.setIndicator("ACTIVE");
		req.setFundStatus("APPROVED");
		req.setComment("Test comment");

		req.setPageSize(10);
		req.setPageNumber(2);
		req.setUserId(99L);
		req.setCallFrom("WEB");
		req.setFormNos("1,2,3");
		req.setGetActionFormData(true);

		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(99L, req.getUserId());
		assertEquals("WEB", req.getCallFrom());
		assertEquals("1,2,3", req.getFormNos());
		assertEquals(true, req.isGetActionFormData());
	}

	@Test
	void testToString() {
		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setFormNo(1L);
		req.setFormId(2L);
		req.setLoggedInUserId("u1");

		String result = req.toString();

		assertEquals(true, result.contains("formNo=1"));
		assertEquals(true, result.contains("formId=2"));
		assertEquals(true, result.contains("loggedInUserId=u1"));
	}

}
