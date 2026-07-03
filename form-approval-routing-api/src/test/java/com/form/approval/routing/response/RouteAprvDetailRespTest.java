package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

class RouteAprvDetailRespTest {

	@Test
	void testDefaultConstructor() {
		RouteAprvDetailResp resp = new RouteAprvDetailResp();

		assertFalse(resp.isSuccess());
		assertNull(resp.getMessage());
		assertNull(resp.getAccessedOn());
		assertNull(resp.getRouteAprvList());
	}

	@Test
	void testParameterizedConstructor() {
		List<RouteAprvResp> list = new ArrayList<>();
		list.add(new RouteAprvResp(1L, 1, 101L, "E101", "John Doe", "Desc", "Alt Name", 1001L));

		RouteAprvDetailResp resp = new RouteAprvDetailResp(true, "Success", "2026-05-22", list);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-05-22", resp.getAccessedOn());
		assertNotNull(resp.getRouteAprvList());
		assertEquals(1, resp.getRouteAprvList().size());
		assertEquals("John Doe", resp.getRouteAprvList().get(0).getApproverName());
	}

	@Test
	void testSettersAndGetters() {
		RouteAprvDetailResp resp = new RouteAprvDetailResp();

		resp.setSuccess(true);
		resp.setMessage("Updated");
		resp.setAccessedOn("2026-06-01");

		List<RouteAprvResp> list = new ArrayList<>();
		RouteAprvResp approver = new RouteAprvResp();
		approver.setApproverName("Alice");
		list.add(approver);

		resp.setRouteAprvList(list);

		assertTrue(resp.isSuccess());
		assertEquals("Updated", resp.getMessage());
		assertEquals("2026-06-01", resp.getAccessedOn());
		assertEquals(1, resp.getRouteAprvList().size());
		assertEquals("Alice", resp.getRouteAprvList().get(0).getApproverName());
	}

	@Test
	void testToString() {
		RouteAprvDetailResp resp = new RouteAprvDetailResp(true, "Msg", "2026-05-22", null);
		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("RouteAprvDetailResp"));
		assertTrue(str.contains("Msg"));
	}
}