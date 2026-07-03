package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateTransportationRequestRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdateTransportationRequestResp resp = new UpdateTransportationRequestResp();

		resp.setSuccess(true);
		resp.setMessage("Transportation request updated successfully");
		resp.setAccessedOn("2026-01-27");
		resp.setId(1001L);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Transportation request updated successfully", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(1001L, resp.getId());
	}

	@Test
	public void testAllArgsConstructor() {
		UpdateTransportationRequestResp resp = new UpdateTransportationRequestResp(false, "Update failed", "2026-01-26",
				2002L);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Update failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(2002L, resp.getId());
	}

	@Test
	void testToString() {
		UpdateTransportationRequestResp resp = new UpdateTransportationRequestResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}
}
