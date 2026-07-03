package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateUserRouteDetailsRespTest {

	private UpdateUserRouteDetailsResp resp;

	@Before
	public void setUp() {
		resp = new UpdateUserRouteDetailsResp(false, "Initial message");
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateUserRouteDetailsResp response = new UpdateUserRouteDetailsResp(true, "Success message");

		assertTrue(response.isSuccess());
		assertEquals("Success message", response.getMessage());
	}

	@Test
	public void testGettersAndSetters() {
		UpdateUserRouteDetailsResp resp = new UpdateUserRouteDetailsResp(true, "Success message");
		resp.setSuccess(true);
		resp.setMessage("Updated message");

		assertTrue(resp.isSuccess());
		assertEquals("Updated message", resp.getMessage());
	}

	@Test
	void testToString() {
		UpdateUserRouteDetailsResp response = new UpdateUserRouteDetailsResp(true, "Success message");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, response.toString());
	}

}
