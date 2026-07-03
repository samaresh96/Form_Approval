package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateGrantFormDetailsRespTest {

	private UpdateGrantFormDetailsResp resp;

	@Before
	public void setUp() {
		resp = new UpdateGrantFormDetailsResp(false, "");
	}

	@Test
	public void testSettersAndGetters() {
		UpdateGrantFormDetailsResp resp = new UpdateGrantFormDetailsResp(false, "");
		resp.setSuccess(true);
		resp.setMessage("Grant update successful");

		assertTrue(resp.isSuccess());
		assertEquals("Grant update successful", resp.getMessage());
	}

	@Test
	public void testAllArgsConstructor() {
		UpdateGrantFormDetailsResp resp = new UpdateGrantFormDetailsResp(false, "Grant update failed");

		assertFalse(resp.isSuccess());
		assertEquals("Grant update failed", resp.getMessage());
	}

	@Test
	void testToString() {
		UpdateGrantFormDetailsResp resp = new UpdateGrantFormDetailsResp(false, "");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
