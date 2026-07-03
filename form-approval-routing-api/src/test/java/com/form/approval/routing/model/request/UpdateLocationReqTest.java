package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateLocationReqTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdateLocationReq req = new UpdateLocationReq();

		// Use setters
		req.setIndicator("UPDATE");
		req.setLocationId(101);
		req.setLocationCode("LOC001");
		req.setShortName("Main Office");

		// Assertions
		assertEquals("UPDATE", req.getIndicator());
		assertEquals(101, req.getLocationId());
		assertEquals("LOC001", req.getLocationCode());
		assertEquals("Main Office", req.getShortName());
	}

	@Test
	public void testAllArgsConstructor() {
		UpdateLocationReq req = new UpdateLocationReq("CREATE", 102, "LOC002", "Branch Office");

		// Assertions
		assertEquals("CREATE", req.getIndicator());
		assertEquals(102, req.getLocationId());
		assertEquals("LOC002", req.getLocationCode());
		assertEquals("Branch Office", req.getShortName());
	}

	@Test
	void testToString() {
		UpdateLocationReq req = new UpdateLocationReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
