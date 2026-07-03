package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserRouteListResponseTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		UserRouteListResponse response = new UserRouteListResponse();

		response.setRouteId(1L);
		response.setRouteUserId(100L);
		response.setFirstName("John");
		response.setRouteName("Route A");
		response.setRouteType("Public");

		assertEquals(1L, response.getRouteId());
		assertEquals(100L, response.getRouteUserId());
		assertEquals("John", response.getFirstName());
		assertEquals("Route A", response.getRouteName());
		assertEquals("Public", response.getRouteType());
	}

	@Test
	public void testAllArgsConstructor() {
		UserRouteListResponse response = new UserRouteListResponse(2L, 200L, "Alice", "Route B", "Private");

		assertEquals(2L, response.getRouteId());
		assertEquals(200L, response.getRouteUserId());
		assertEquals("Alice", response.getFirstName());
		assertEquals("Route B", response.getRouteName());
		assertEquals("Private", response.getRouteType());
	}

	@Test
	void testToString() {
		UserRouteListResponse resp = new UserRouteListResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
