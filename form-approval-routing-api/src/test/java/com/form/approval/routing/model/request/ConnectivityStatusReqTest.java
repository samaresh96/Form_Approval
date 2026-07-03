package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConnectivityStatusReqTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setFormNo(123L);
		req.setLoggedInUserId("user1");
		req.setFundStatus("APPROVED");
		req.setComment("Test comment");
		req.setIndicator("IND1");
		req.setConnectivityFormData(true);
		req.setFormNos("1,2,3");
		req.setPageSize(10);
		req.setPageNumber(2);
		req.setUserId(999L);
		req.setCallFrom("UI");

		assertEquals(123L, req.getFormNo());
		assertEquals("user1", req.getLoggedInUserId());
		assertEquals("APPROVED", req.getFundStatus());
		assertEquals("Test comment", req.getComment());
		assertEquals("IND1", req.getIndicator());
		assertTrue(req.isConnectivityFormData());
		assertEquals("1,2,3", req.getFormNos());
		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(999L, req.getUserId());
		assertEquals("UI", req.getCallFrom());
	}

	@Test
	void testAllArgsConstructor() {
		ConnectivityStatusReq req = new ConnectivityStatusReq(101L, "user2", "PENDING", "comment", "IND2", false,
				"10,20", 5, 1, 888L, "API");

		assertEquals(101L, req.getFormNo());
		assertEquals("user2", req.getLoggedInUserId());
		assertEquals("PENDING", req.getFundStatus());
		assertEquals("comment", req.getComment());
		assertEquals("IND2", req.getIndicator());
		assertFalse(req.isConnectivityFormData());
		assertEquals("10,20", req.getFormNos());
		assertEquals(5, req.getPageSize());
		assertEquals(1, req.getPageNumber());
		assertEquals(888L, req.getUserId());
		assertEquals("API", req.getCallFrom());
	}

	@Test
	void testToStringContainsValues() {
		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setFormNo(1L);
		req.setLoggedInUserId("abc");

		String result = req.toString();

		assertTrue(result.contains("formNo=1"));
		assertTrue(result.contains("loggedInUserId=abc"));
		assertTrue(result.contains("ConnectivityStatusReq"));
	}
}