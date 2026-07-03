package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

class AllRouteDetailsRespTest {

	@Test
	void testDefaultConstructor() {
		AllRouteDetailsResp resp = new AllRouteDetailsResp();

		assertFalse(resp.isSuccess());
		assertNull(resp.getMessage());
		assertNull(resp.getAccessedOn());
		assertNull(resp.getAllRouteList());
		assertEquals(0L, resp.getTotalCount());
	}

	@Test
	void testParameterizedConstructor() {
		List<AllRouteListResp> routes = new ArrayList<>();
		routes.add(new AllRouteListResp(1L, 101L, "Route1", "TypeA", 3L, "Initiator1", true));

		AllRouteDetailsResp resp = new AllRouteDetailsResp(true, "Success", "2026-05-22", routes, 1L);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-05-22", resp.getAccessedOn());
		assertEquals(routes, resp.getAllRouteList());
		assertEquals(1L, resp.getTotalCount());
	}

	@Test
	void testSettersAndGetters() {
		AllRouteDetailsResp resp = new AllRouteDetailsResp();

		List<AllRouteListResp> routes = new ArrayList<>();
		routes.add(new AllRouteListResp(2L, 102L, "Route2", "TypeB", 5L, "Initiator2", false));

		resp.setSuccess(true);
		resp.setMessage("Updated");
		resp.setAccessedOn("2026-06-01");
		resp.setAllRouteList(routes);
		resp.setTotalCount(10L);

		assertTrue(resp.isSuccess());
		assertEquals("Updated", resp.getMessage());
		assertEquals("2026-06-01", resp.getAccessedOn());
		assertEquals(routes, resp.getAllRouteList());
		assertEquals(10L, resp.getTotalCount());
	}

	@Test
	void testToString() {
		List<AllRouteListResp> routes = new ArrayList<>();
		routes.add(new AllRouteListResp(3L, 103L, "Route3", "TypeC", 2L, "Initiator3", true));

		AllRouteDetailsResp resp = new AllRouteDetailsResp(true, "Message", "2026-05-22", routes, 1L);

		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("AllRouteDetailsResp"));
		assertTrue(str.contains("Message"));
		assertTrue(str.contains("1"));
	}
}