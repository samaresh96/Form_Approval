package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DownloadActionFormReqTest {

	@Test
	public void testDefaultConstructor() {
		DownloadActionFormReq req = new DownloadActionFormReq();

		assertEquals(0L, req.getFormNo());
		assertNull(req.getAbbreviation());
	}

	@Test
	public void testParameterizedConstructor() {
		long formNo = 101L;
		String abbreviation = "ABC";

		DownloadActionFormReq req = new DownloadActionFormReq(formNo, abbreviation);

		assertEquals(formNo, req.getFormNo());
		assertEquals(abbreviation, req.getAbbreviation());
	}

	@Test
	public void testSettersAndGetters() {
		DownloadActionFormReq req = new DownloadActionFormReq();

		long formNo = 202L;
		String abbreviation = "XYZ";

		req.setFormNo(formNo);
		req.setAbbreviation(abbreviation);

		assertEquals(formNo, req.getFormNo());
		assertEquals(abbreviation, req.getAbbreviation());
	}

	@Test
	void testToString() {
		DownloadActionFormReq req = new DownloadActionFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
