package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GrantDetailXmlString;

@SpringBootTest
class GetDriverInfoRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetDriverInfoResp resp = new GetDriverInfoResp();

		// Use setters
		resp.setId(100L);
		resp.setDriverId(200L);
		resp.setDriverName("John Doe");
		resp.setStatus(true);

		// Assert values via getters
		assertEquals(100L, resp.getId());
		assertEquals(200L, resp.getDriverId());
		assertEquals("John Doe", resp.getDriverName());
		assertTrue(resp.isStatus());
	}

	@Test
	public void testAllArgsConstructor() {
		GetDriverInfoResp resp = new GetDriverInfoResp(101L, 201L, "Jane Smith", false);

		// Assert constructor values
		assertEquals(101L, resp.getId());
		assertEquals(201L, resp.getDriverId());
		assertEquals("Jane Smith", resp.getDriverName());
		assertFalse(resp.isStatus());
	}

	@Test
	void testToString() {
		GetDriverInfoResp resp = new GetDriverInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
