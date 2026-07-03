package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateLocationRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdateLocationResp resp = new UpdateLocationResp();

		resp.setSuccess(true);
		resp.setMessage("Location updated successfully");
		resp.setAccessedOn("2026-01-27");
		resp.setId(101L);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Location updated successfully", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(101L, resp.getId());
	}

	@Test
	public void testAllArgsConstructor() {
		UpdateLocationResp resp = new UpdateLocationResp(false, "Update failed", "2026-01-26", 202L);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Update failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(202L, resp.getId());
	}

	@Test
	void testToString() {
		UpdateLocationResp resp = new UpdateLocationResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
