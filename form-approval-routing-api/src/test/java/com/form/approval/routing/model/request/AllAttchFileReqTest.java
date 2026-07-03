package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AllAttchFileReqTest {

	@Test
	public void testAllArgsConstructor() {
		AllAttchFileReq req = new AllAttchFileReq("APPROVED", "2025-01-01", "2025-01-31", "FORM01",0l,0l,"zipFileName","zipsubFolderName");

		assertEquals("APPROVED", req.getFormStatus());
		assertEquals("2025-01-01", req.getStartFinalizedDate());
		assertEquals("2025-01-31", req.getEndFinalizedDate());
		assertEquals("FORM01", req.getFormAbbvr());
	}

	@Test
	public void testSettersAndGetters() {
		AllAttchFileReq req = new AllAttchFileReq("PENDING", "2025-02-01", "2025-02-28", "FORM02",0l,0l,"zipFileName","zipsubFolderName");

		req.setFormStatus("COMPLETED");
		req.setStartFinalizedDate("2025-03-01");
		req.setEndFinalizedDate("2025-03-31");
		req.setFormAbbvr("FORM03");

		assertEquals("COMPLETED", req.getFormStatus());
		assertEquals("2025-03-01", req.getStartFinalizedDate());
		assertEquals("2025-03-31", req.getEndFinalizedDate());
		assertEquals("FORM03", req.getFormAbbvr());
	}

	@Test
	void testToString() {
		AllAttchFileReq resp = new AllAttchFileReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
