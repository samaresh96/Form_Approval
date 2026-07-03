package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LocationInfoReqTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		LocationInfoReq req = new LocationInfoReq();

		// Use setters
		req.setConfigKeys("Key1,Key2");
		req.setLocationId(101);
		req.setPagesize(20);
		req.setPagenumber(1);

		// Assertions
		assertEquals("Key1,Key2", req.getConfigKeys());
		assertEquals(101, req.getLocationId());
		assertEquals(20, req.getPagesize());
		assertEquals(1, req.getPagenumber());
	}

	@Test
	public void testAllArgsConstructor() {
		LocationInfoReq req = new LocationInfoReq("KeyA,KeyB", 102, 25, 2, null, null);

		// Assertions
		assertEquals("KeyA,KeyB", req.getConfigKeys());
		assertEquals(102, req.getLocationId());
		assertEquals(25, req.getPagesize());
		assertEquals(2, req.getPagenumber());
	}

	@Test
	void testToString() {
		LocationInfoReq req = new LocationInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
