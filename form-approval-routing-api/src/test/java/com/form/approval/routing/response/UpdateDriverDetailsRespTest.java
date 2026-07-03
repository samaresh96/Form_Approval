package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GrantDetailXmlString;

@SpringBootTest
class UpdateDriverDetailsRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		UpdateDriverDetailsResp resp = new UpdateDriverDetailsResp();

		resp.setSuccess(true);
		resp.setMessage("Driver updated successfully");
		resp.setAccessedOn("2024-03-15");
		resp.setId(101L);

		assertTrue(resp.isSuccess());
		assertEquals("Driver updated successfully", resp.getMessage());
		assertEquals("2024-03-15", resp.getAccessedOn());
		assertEquals(101L, resp.getId());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateDriverDetailsResp resp = new UpdateDriverDetailsResp(true, "Update completed", "2024-03-16", 202L);

		assertTrue(resp.isSuccess());
		assertEquals("Update completed", resp.getMessage());
		assertEquals("2024-03-16", resp.getAccessedOn());
		assertEquals(202L, resp.getId());
	}

	@Test
	void testToString() {
		UpdateDriverDetailsResp resp = new UpdateDriverDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
