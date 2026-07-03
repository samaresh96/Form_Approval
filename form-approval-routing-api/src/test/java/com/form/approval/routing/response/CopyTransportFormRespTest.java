package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CopyTransportFormRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		CopyTransportFormResp form = new CopyTransportFormResp();

		form.setSuccess(true);
		form.setMessage("Copied successfully");
		form.setAccessedOn("2026-01-27");
		form.setId(101L);

		assertTrue(form.isSuccess());
		assertEquals("Copied successfully", form.getMessage());
		assertEquals("2026-01-27", form.getAccessedOn());
		assertEquals(101L, form.getId());
	}

	@Test
	public void testAllArgsConstructor() {
		CopyTransportFormResp form = new CopyTransportFormResp(false, "Failed", "2026-01-26", 102L);

		assertFalse(form.isSuccess());
		assertEquals("Failed", form.getMessage());
		assertEquals("2026-01-26", form.getAccessedOn());
		assertEquals(102L, form.getId());
	}
	
	@Test
	public void testConstructorWithTransportDetailResp() {

		TransportDetailResp detailResp = new TransportDetailResp();

		CopyTransportFormResp form = new CopyTransportFormResp(true, "Success", "2026-01-28", 200L, detailResp);

		assertTrue(form.isSuccess());
		assertEquals("Success", form.getMessage());
		assertEquals("2026-01-28", form.getAccessedOn());
		assertEquals(200L, form.getId());
		assertEquals(detailResp, form.getTransportDetailResp());
	}

	@Test
	void testToString() {
		CopyTransportFormResp req = new CopyTransportFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
