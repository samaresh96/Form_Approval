package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetAdditionalAccessDetailsRespTest {

	@Test
	public void testDefaultConstructor() {
		GetAdditionalAccessDetailsResp resp = new GetAdditionalAccessDetailsResp();

		assertEquals(0L, resp.getId());
		assertNull(resp.getAccessType());
		assertNull(resp.getAccessTypeName());
	}

	@Test
	public void testParameterizedConstructor() {
		GetAdditionalAccessDetailsResp resp = new GetAdditionalAccessDetailsResp(101L, "READ", "Read Access");

		assertEquals(101L, resp.getId());
		assertEquals("READ", resp.getAccessType());
		assertEquals("Read Access", resp.getAccessTypeName());
	}

	@Test
	public void testGettersAndSetters() {
		GetAdditionalAccessDetailsResp resp = new GetAdditionalAccessDetailsResp();

		resp.setId(202L);
		resp.setAccessType("WRITE");
		resp.setAccessTypeName("Write Access");

		assertEquals(202L, resp.getId());
		assertEquals("WRITE", resp.getAccessType());
		assertEquals("Write Access", resp.getAccessTypeName());
	}

	@Test
	void testToString() {
		GetAdditionalAccessDetailsResp resp = new GetAdditionalAccessDetailsResp(303L, "EXECUTE", "Execute Access");

		String toStr = resp.toString();

		// The toString output should contain all fields
		assertTrue(toStr.contains("id=303"));
		assertTrue(toStr.contains("accessType=EXECUTE"));
		assertTrue(toStr.contains("accessTypeName=Execute Access"));
	}
}
