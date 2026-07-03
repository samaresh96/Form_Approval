package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DeleteDocumentReqTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		DeleteDocumentReq req = new DeleteDocumentReq();

		req.setActionFormDocId(10);
		req.setAbbreviation("ABC");
		req.setFormNo(100L);

		assertEquals(10, req.getActionFormDocId());
		assertEquals("ABC", req.getAbbreviation());
		assertEquals(100L, req.getFormNo());
	}

	@Test
	void testAllArgsConstructor() {
		DeleteDocumentReq req = new DeleteDocumentReq(20, "XYZ", 200L);

		assertEquals(20, req.getActionFormDocId());
		assertEquals("XYZ", req.getAbbreviation());
		assertEquals(200L, req.getFormNo());
	}

	@Test
	void testToString() {
		DeleteDocumentReq req = new DeleteDocumentReq(30, "DOC", 300L);

		String result = req.toString();

		assertTrue(result.contains("DeleteDocumentReq"));
		assertTrue(result.contains("30"));
		assertTrue(result.contains("DOC"));
		assertTrue(result.contains("300"));
	}
}