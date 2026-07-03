package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserRouteListRespTest {

	private UserRouteListResp resp;

	@Test
	public void testNoArgsConstructorAndSettersGetters() {
		UserRouteListResp resp = new UserRouteListResp();

		resp.setId(1L);
		resp.setRouteId(100L);
		resp.setUserId("U001");
		resp.setUserName("John");
		resp.setRouteName("RouteA");
		resp.setRouteType("Public");
		resp.setUserRouteId(500L);

		assertEquals(1L, resp.getId());
		assertEquals(100L, resp.getRouteId());
		assertEquals("U001", resp.getUserId());
		assertEquals("John", resp.getUserName());
		assertEquals("RouteA", resp.getRouteName());
		assertEquals("Public", resp.getRouteType());
		assertEquals(500L, resp.getUserRouteId());
	}

	@Test
	public void testAllArgsConstructor() {
		UserRouteListResp resp = new UserRouteListResp(2L, 200L, "U002", "Alice", "RouteB", "Private", 600L);

		assertEquals(2L, resp.getId());
		assertEquals(200L, resp.getRouteId());
		assertEquals("U002", resp.getUserId());
		assertEquals("Alice", resp.getUserName());
		assertEquals("RouteB", resp.getRouteName());
		assertEquals("Private", resp.getRouteType());
		assertEquals(600L, resp.getUserRouteId());
	}

	@Test
	void testToString() {
		UserRouteListResp resp = new UserRouteListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
