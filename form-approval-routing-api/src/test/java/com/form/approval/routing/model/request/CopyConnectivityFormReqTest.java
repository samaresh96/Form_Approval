package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CopyConnectivityFormReqTest {

	@Test
	void testNoArgsConstructor() {
		CopyConnectivityFormReq req = new CopyConnectivityFormReq();
		assertNotNull(req);
	}

	@Test
	void testAllArgsConstructorAndGetters() {
		CopyConnectivityFormReq req = new CopyConnectivityFormReq(100L, 200L, 300L, null);

		assertEquals(100L, req.getFormNo());
		assertEquals(200L, req.getFormId());
		assertEquals(300L, req.getInitiatedBy());
	}

	@Test
	void testSetters() {
		CopyConnectivityFormReq req = new CopyConnectivityFormReq();

		req.setFormNo(10L);
		req.setFormId(20L);
		req.setInitiatedBy(30L);

		assertEquals(10L, req.getFormNo());
		assertEquals(20L, req.getFormId());
		assertEquals(30L, req.getInitiatedBy());
	}

	@Test
	void testToString() {
		CopyConnectivityFormReq req = new CopyConnectivityFormReq(1L, 2L, 3L, null);

		String result = req.toString();

		assertTrue(result.contains("formNo=1"));
		assertTrue(result.contains("formId=2"));
		assertTrue(result.contains("initiatedBy=3"));
	}
}