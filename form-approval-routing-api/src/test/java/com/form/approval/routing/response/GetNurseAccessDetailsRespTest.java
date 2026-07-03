package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetNurseAccessDetailsRespTest {

	@Test
	public void testDefaultConstructor() {
		GetNurseAccessDetailsResp resp = new GetNurseAccessDetailsResp();

		assertEquals(0L, resp.getId());
		assertNull(resp.getAccessType());
		assertNull(resp.getAccessTypeName());
	}

	@Test
	public void testParameterizedConstructor() {
		GetNurseAccessDetailsResp resp = new GetNurseAccessDetailsResp(101L, "READ", "Read Access");

		assertEquals(101L, resp.getId());
		assertEquals("READ", resp.getAccessType());
		assertEquals("Read Access", resp.getAccessTypeName());
	}

	@Test
	public void testGettersAndSetters() {
		GetNurseAccessDetailsResp resp = new GetNurseAccessDetailsResp();

		resp.setId(202L);
		resp.setAccessType("WRITE");
		resp.setAccessTypeName("Write Access");

		assertEquals(202L, resp.getId());
		assertEquals("WRITE", resp.getAccessType());
		assertEquals("Write Access", resp.getAccessTypeName());
	}

	@Test
	void testToString() {
	    GetNurseAccessDetailsResp resp =
	            new GetNurseAccessDetailsResp(101L, "READ", "Read Access");

	    String expected =
	            "GetNurseAccessDetailsResp [id=101, accessType=READ, accessTypeName=Read Access]";

	    assertEquals(expected, resp.toString());
	}

}
