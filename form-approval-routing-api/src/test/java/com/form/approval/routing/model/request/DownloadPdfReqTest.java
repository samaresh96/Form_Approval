package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DownloadPdfReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		DownloadPdfReq req = new DownloadPdfReq();

		req.setFormNo(1001L);
		req.setAbbreviation("FORM");
		req.setReturnType("PDF");
		req.setMultipleFormNo("1001,1002");

		assertEquals(1001L, req.getFormNo());
		assertEquals("FORM", req.getAbbreviation());
		assertEquals("PDF", req.getReturnType());
		assertEquals("1001,1002", req.getMultipleFormNo());
	}

	@Test
	public void testAllArgsConstructor() {
		DownloadPdfReq req = new DownloadPdfReq(2002L, "ABBR", "DOWNLOAD", "2002,2003", null);

		assertEquals(2002L, req.getFormNo());
		assertEquals("ABBR", req.getAbbreviation());
		assertEquals("DOWNLOAD", req.getReturnType());
		assertEquals("2002,2003", req.getMultipleFormNo());
	}

	@Test
	public void testMultipleFormNoNull() {
		DownloadPdfReq req = new DownloadPdfReq(3003L, "TEST", "VIEW", null, null);

		assertNull(req.getMultipleFormNo());
	}

	@Test
	void testToString() {
		DownloadPdfReq req = new DownloadPdfReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
