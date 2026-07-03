package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransportReportReqTest {

	private TransportReportReq transportReportReq;

	@Before
	public void setUp() {
		transportReportReq = new TransportReportReq();
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		TransportReportReq req = new TransportReportReq();

		req.setFormNo(1234L);
		req.setFilePdfName("report.pdf");

		assertEquals(1234L, req.getFormNo());
		assertEquals("report.pdf", req.getFilePdfName());
	}

	@Test
	public void testParameterizedConstructor() {
		TransportReportReq req = new TransportReportReq(5678L, "transport_report.pdf");

		assertEquals(5678L, req.getFormNo());
		assertEquals("transport_report.pdf", req.getFilePdfName());
	}

	@Test
	void testToString() {
		TransportReportReq req = new TransportReportReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
