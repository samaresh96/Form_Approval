package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DeleteDocResponseTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		DeleteDocResponse resp = new DeleteDocResponse();

		resp.setSuccess(true);
		resp.setMessage("Document deleted successfully");

		assertTrue(resp.isSuccess());
		assertEquals("Document deleted successfully", resp.getMessage());
	}

	@Test
	public void testParameterizedConstructor() {
		DeleteDocResponse resp = new DeleteDocResponse(false, "Document not found");

		assertFalse(resp.isSuccess());
		assertEquals("Document not found", resp.getMessage());
	}

	@Test
	void testToString() {
		DeleteDocResponse resp = new DeleteDocResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
