package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetClerkAccessDetailsRespTest {

	@Test
	void testDefaultConstructor() {
		GetClerkAccessDetailsResp resp = new GetClerkAccessDetailsResp();

		assertEquals(0L, resp.getId());
		assertNull(resp.getAccessType());
		assertNull(resp.getAccessTypeName());
	}

	@Test
	void testParameterizedConstructor() {
		GetClerkAccessDetailsResp resp = new GetClerkAccessDetailsResp(101L, "READ", "Read Access");

		assertEquals(101L, resp.getId());
		assertEquals("READ", resp.getAccessType());
		assertEquals("Read Access", resp.getAccessTypeName());
	}

	@Test
	void testGettersAndSetters() {
		GetClerkAccessDetailsResp resp = new GetClerkAccessDetailsResp();

		resp.setId(202L);
		resp.setAccessType("WRITE");
		resp.setAccessTypeName("Write Access");

		assertEquals(202L, resp.getId());
		assertEquals("WRITE", resp.getAccessType());
		assertEquals("Write Access", resp.getAccessTypeName());
	}

	@Test
	void testToString() {
		GetClerkAccessDetailsResp resp = new GetClerkAccessDetailsResp(303L, "EXECUTE", "Execute Access");

		String toStr = resp.toString();

		// Ensure the toString contains all field values
		assertTrue(toStr.contains("id=303"));
		assertTrue(toStr.contains("accessType=EXECUTE"));
		assertTrue(toStr.contains("accessTypeName=Execute Access"));
	}
}