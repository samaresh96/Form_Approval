package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserRouteInfoReqTest {

	@Test
	public void testNoArgsConstructor() {
		GetUserRouteInfoReq req = new GetUserRouteInfoReq();
		assertNotNull(req);
	}

	@Test
	public void testAllArgsConstructor() {
		GetUserRouteInfoReq req = new GetUserRouteInfoReq(101L, 202L, "CONFIG_KEY", "LOOKUP_TYPE", "ADMIN", "EXPRESS");

		assertEquals(101L, req.getUserId());
		assertEquals(202L, req.getRouteId());
		assertEquals("CONFIG_KEY", req.getConfigKeys());
		assertEquals("LOOKUP_TYPE", req.getLookupType());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("EXPRESS", req.getRouteType());
	}

	@Test
	public void testGettersAndSetters() {
		GetUserRouteInfoReq req = new GetUserRouteInfoReq();

		req.setUserId(303L);
		req.setRouteId(404L);
		req.setConfigKeys("KEY_123");
		req.setLookupType("TYPE_A");
		req.setUserType("USER");
		req.setRouteType("LOCAL");

		assertEquals(303L, req.getUserId());
		assertEquals(404L, req.getRouteId());
		assertEquals("KEY_123", req.getConfigKeys());
		assertEquals("TYPE_A", req.getLookupType());
		assertEquals("USER", req.getUserType());
		assertEquals("LOCAL", req.getRouteType());
	}

	@Test
	void testToString() {
		GetUserRouteInfoReq req = new GetUserRouteInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
