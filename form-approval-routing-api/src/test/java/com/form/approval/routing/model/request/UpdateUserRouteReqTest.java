package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateUserRouteReqTest {

	private UpdateUserRouteReq updateUserRouteReq;

	@Before
	public void setUp() {
		updateUserRouteReq = new UpdateUserRouteReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(updateUserRouteReq);
	}

	@Test
	public void testParameterizedConstructor() {
		List<RouteDetailsXmlString> routeList = new ArrayList<>();
		routeList.add(new RouteDetailsXmlString(1L, 1, 1001L, "Step 1", "Y"));
		routeList.add(new RouteDetailsXmlString(2L, 2, 1002L, "Step 2", "N"));

		UpdateUserRouteReq req = new UpdateUserRouteReq(10L, 100L, 200L, "Approval Route", "TYPE_A", "Y", routeList,
				"avbhtstg");

		assertEquals(10L, req.getUserRouteId());
		assertEquals(100L, req.getUserId());
		assertEquals(200L, req.getRouteId());
		assertEquals("Approval Route", req.getRouteName());
		assertEquals("TYPE_A", req.getRouteType());
		assertEquals("Y", req.getIndicator());
		assertEquals(2, req.getRouteList().size());
	}

	@Test
	public void testGettersAndSetters() {
		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();
		List<RouteDetailsXmlString> routeList = new ArrayList<>();
		routeList.add(new RouteDetailsXmlString(3L, 1, 3001L, "Step A", "Y"));

		updateUserRouteReq.setUserRouteId(20L);
		updateUserRouteReq.setUserId(200L);
		updateUserRouteReq.setRouteId(400L);
		updateUserRouteReq.setRouteName("New Route");
		updateUserRouteReq.setRouteType("TYPE_B");
		updateUserRouteReq.setIndicator("N");
		updateUserRouteReq.setRouteList(routeList);
		updateUserRouteReq.setLoggedInUserId("newuser");

		assertEquals(20L, updateUserRouteReq.getUserRouteId());
		assertEquals(200L, updateUserRouteReq.getUserId());
		assertEquals(400L, updateUserRouteReq.getRouteId());
		assertEquals("New Route", updateUserRouteReq.getRouteName());
		assertEquals("TYPE_B", updateUserRouteReq.getRouteType());
		assertEquals("N", updateUserRouteReq.getIndicator());
		assertEquals(1, updateUserRouteReq.getRouteList().size());
		assertEquals("Step A", updateUserRouteReq.getRouteList().get(0).getDescription());
		assertEquals("newuser", updateUserRouteReq.getLoggedInUserId());
	}

	@Test
	void testToString() {
		UpdateUserRouteReq req = new UpdateUserRouteReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
