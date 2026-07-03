package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetEmpLocDetailsRespTest {

	@Test
	public void testDefaultConstructor() {
		GetEmpLocDetailsResp resp = new GetEmpLocDetailsResp();

		assertEquals(0L, resp.getId());
		assertNull(resp.getLocationType());
		assertNull(resp.getLocationTypeName());
	}

	@Test
	public void testParameterizedConstructor() {
		GetEmpLocDetailsResp resp = new GetEmpLocDetailsResp(101L, "OFFICE", "Office Location");

		assertEquals(101L, resp.getId());
		assertEquals("OFFICE", resp.getLocationType());
		assertEquals("Office Location", resp.getLocationTypeName());
	}

	@Test
	public void testGettersAndSetters() {
		GetEmpLocDetailsResp resp = new GetEmpLocDetailsResp();

		resp.setId(202L);
		resp.setLocationType("REMOTE");
		resp.setLocationTypeName("Remote Location");

		assertEquals(202L, resp.getId());
		assertEquals("REMOTE", resp.getLocationType());
		assertEquals("Remote Location", resp.getLocationTypeName());
	}

	@Test
	void testToString() {
		GetEmpLocDetailsResp resp = new GetEmpLocDetailsResp(101L, "READ", "Read Access");

		String expected = "GetEmpLocDetailsResp [id=101, accessType=READ, accessTypeName=Read Access]";

		assertEquals(expected, resp.toString());
	}

}
