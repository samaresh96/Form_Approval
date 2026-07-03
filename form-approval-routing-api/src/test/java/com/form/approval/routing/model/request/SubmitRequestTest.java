package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SubmitRequestTest {

	private SubmitRequest submitRequest;

	@Before
	public void setUp() {
		submitRequest = new SubmitRequest();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(submitRequest);
	}

	@Test
	public void testParameterizedConstructor() {
		SubmitRequest req = new SubmitRequest(1L, true, "J.D.", "1234567890", "123 Main St", "Request Description",
				"PENDING", "Y");

		assertEquals(1L, req.getId());
		assertTrue(req.isConvicted());
		assertEquals("J.D.", req.getInitials());
		assertEquals("1234567890", req.getPhoneNumber());
		assertEquals("123 Main St", req.getAddress());
		assertEquals("Request Description", req.getRequest());
		assertEquals("PENDING", req.getStatus());
		assertEquals("Y", req.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		SubmitRequest submitRequest = new SubmitRequest(1L, true, "J.D.", "1234567890", "123 Main St",
				"Request Description", "PENDING", "Y");
		submitRequest.setId(10L);
		submitRequest.setConvicted(false);
		submitRequest.setInitials("A.B.");
		submitRequest.setPhoneNumber("0987654321");
		submitRequest.setAddress("456 Elm St");
		submitRequest.setRequest("New Request");
		submitRequest.setStatus("APPROVED");
		submitRequest.setIndicator("N");

		assertEquals(10L, submitRequest.getId());
		assertFalse(submitRequest.isConvicted());
		assertEquals("A.B.", submitRequest.getInitials());
		assertEquals("0987654321", submitRequest.getPhoneNumber());
		assertEquals("456 Elm St", submitRequest.getAddress());
		assertEquals("New Request", submitRequest.getRequest());
		assertEquals("APPROVED", submitRequest.getStatus());
		assertEquals("N", submitRequest.getIndicator());
	}

	@Test
	void testToString() {
		SubmitRequest req = new SubmitRequest(1L, true, "J.D.", "1234567890", "123 Main St", "Request Description",
				"PENDING", "Y");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
