package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CopyActionFormRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		CopyActionFormResp resp = new CopyActionFormResp();

		resp.setSuccess(true);
		resp.setMessage("Operation completed successfully");
		resp.setAccessedOn("2026-01-27 12:00");
		resp.setId(101L);

		ActionFormDetailsFinalResp details = new ActionFormDetailsFinalResp();
		resp.setActionFormDetailsFinalResp(details);

		assertTrue(resp.isSuccess());
		assertEquals("Operation completed successfully", resp.getMessage());
		assertEquals("2026-01-27 12:00", resp.getAccessedOn());
		assertEquals(101L, resp.getId());

		assertNotNull(resp.getActionFormDetailsFinalResp());
		assertEquals(details, resp.getActionFormDetailsFinalResp());
	}

	@Test
	public void testAllArgsConstructor() {
		CopyActionFormResp resp = new CopyActionFormResp(false, "Operation failed", "2026-01-26 15:30", 102L);

		assertFalse(resp.isSuccess());
		assertEquals("Operation failed", resp.getMessage());
		assertEquals("2026-01-26 15:30", resp.getAccessedOn());
		assertEquals(102L, resp.getId());
	}

	@Test
	public void testAllArgsConstructorWithActionFormDetailsFinalResp() {

		ActionFormDetailsFinalResp details = new ActionFormDetailsFinalResp();

		CopyActionFormResp resp = new CopyActionFormResp(true, "Success", "2026-01-27", 200L, details);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(200L, resp.getId());
		assertEquals(details, resp.getActionFormDetailsFinalResp());
	}

	@Test
	void testToString() {

		ActionFormDetailsFinalResp details = new ActionFormDetailsFinalResp();

		CopyActionFormResp resp = new CopyActionFormResp(true, "Success", "2026-01-27", 200L, details);

		String expected = "CopyActionFormResp [success=true, message=Success, accessedOn=2026-01-27, id=200, actionFormDetailsFinalResp="
				+ details + "]";

		assertEquals(expected, resp.toString());
	}
}