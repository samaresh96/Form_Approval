package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RouteInfoRespTest {

	private RouteInfoResp routeInfoResp;

	@Before
	public void setUp() {
		routeInfoResp = new RouteInfoResp();
	}

	private <T> List<T> createSampleList(T element) {
		List<T> list = new ArrayList<>();
		list.add(element);
		return list;
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(routeInfoResp);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("key", "value");

		UserResponse user = new UserResponse(); // create minimal object
		UserRouteResponse existingRoute = new UserRouteResponse();
		LookupDetails lookup = new LookupDetails();
		UserRouteListResp userRoute = new UserRouteListResp();
		UserRouteDetailListResp allRoute = new UserRouteDetailListResp();
		ApprvRouteListResp apprvRoute = new ApprvRouteListResp();

		RouteInfoResp resp = new RouteInfoResp();

		assertTrue(resp.isSuccess());
		assertEquals("Message", resp.getMessage());
		assertEquals("2026-01-16T12:00", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertEquals(1, resp.getUserList().size());
		assertEquals(1, resp.getExistingRouteList().size());
		assertEquals(1, resp.getLookupList().size());
		assertEquals(1, resp.getUserRouteList().size());
		assertEquals(1, resp.getAllRouteList().size());
		assertEquals(1, resp.getApprvRouteList().size());
	}

	@Test
	public void testGettersAndSetters() {
		Map<String, String> config = new HashMap<>();
		config.put("key2", "value2");

		UserResponse user = new UserResponse();
		UserRouteListResponse existingRoute = new UserRouteListResponse();
		LookupDetails lookup = new LookupDetails();
		UserRouteListResp userRoute = new UserRouteListResp();
		UserRouteDetailListResp allRoute = new UserRouteDetailListResp();
		ApprvRouteListResp apprvRoute = new ApprvRouteListResp();

		RouteInfoResp routeInfoResp = new RouteInfoResp();

		routeInfoResp.setSuccess(false);
		routeInfoResp.setMessage("Test message");
		routeInfoResp.setAccessedOn("2026-01-16T14:00");
		routeInfoResp.setConfigList(config);
		routeInfoResp.setUserList(createSampleList(user));
		routeInfoResp.setxistingRouteList(createSampleList(existingRoute));
		routeInfoResp.setLookupList(createSampleList(lookup));
		routeInfoResp.setUserRouteList(createSampleList(userRoute));
		routeInfoResp.setAllRouteList(createSampleList(allRoute));
		routeInfoResp.setApprvRouteList(createSampleList(apprvRoute));

		assertFalse(routeInfoResp.isSuccess());
		assertEquals("Test message", routeInfoResp.getMessage());
		assertEquals("2026-01-16T14:00", routeInfoResp.getAccessedOn());
		assertEquals(1, routeInfoResp.getConfigList().size());
		assertEquals(1, routeInfoResp.getUserList().size());
		assertEquals(1, routeInfoResp.getExistingRouteList().size());
		assertEquals(1, routeInfoResp.getLookupList().size());
		assertEquals(1, routeInfoResp.getUserRouteList().size());
		assertEquals(1, routeInfoResp.getAllRouteList().size());
		assertEquals(1, routeInfoResp.getApprvRouteList().size());
	}

	@Test
	void testToString() {
		RouteInfoResp routeInfoResp = new RouteInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, routeInfoResp.toString());
	}
}
