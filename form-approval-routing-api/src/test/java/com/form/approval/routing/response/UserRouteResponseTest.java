package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserRouteResponseTest {

	private UserRouteResponse resp;

	@Before
	public void setUp() {
		resp = new UserRouteResponse();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		UserRouteResponse response = new UserRouteResponse();

		assertEquals(101L, response.getRouteId());
		assertEquals("Route A", response.getRouteName());
		assertEquals("Approval", response.getRouteType());
	}

	@Test
	public void testGettersAndSetters() {
		UserRouteResponse resp = new UserRouteResponse();
		resp.setRouteId(202L);
		resp.setRouteName("Route B");
		resp.setRouteType("Notification");

		assertEquals(202L, resp.getRouteId());
		assertEquals("Route B", resp.getRouteName());
		assertEquals("Notification", resp.getRouteType());
	}

	@Test
	void testToString() {
		UserRouteResponse resp = new UserRouteResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
