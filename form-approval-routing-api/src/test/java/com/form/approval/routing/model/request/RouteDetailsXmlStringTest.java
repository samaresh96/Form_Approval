package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RouteDetailsXmlStringTest {

	private RouteDetailsXmlString routeDetailsXmlString;

	@Before
	public void setUp() {
		routeDetailsXmlString = new RouteDetailsXmlString();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(routeDetailsXmlString);
	}

	@Test
	public void testParameterizedConstructor() {
		RouteDetailsXmlString req = new RouteDetailsXmlString(1001L, 1, 5001L, "Approval step 1", "Y");

		assertEquals(1001L, req.getRouteDetailId());
		assertEquals(1, req.getRank());
		assertEquals(5001L, req.getApproverId());
		assertEquals("Approval step 1", req.getDescription());
		assertEquals("Y", req.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		RouteDetailsXmlString routeDetailsXmlString = new RouteDetailsXmlString(1001L, 1, 5001L, "Approval step 1",
				"Y");
		routeDetailsXmlString.setRouteDetailId(2002L);
		routeDetailsXmlString.setRank(2);
		routeDetailsXmlString.setApproverId(6002L);
		routeDetailsXmlString.setDescription("Approval step 2");
		routeDetailsXmlString.setIndicator("N");

		assertEquals(2002L, routeDetailsXmlString.getRouteDetailId());
		assertEquals(2, routeDetailsXmlString.getRank());
		assertEquals(6002L, routeDetailsXmlString.getApproverId());
		assertEquals("Approval step 2", routeDetailsXmlString.getDescription());
		assertEquals("N", routeDetailsXmlString.getIndicator());
	}

	@Test
	void testToString() {
		RouteDetailsXmlString routeDetailsXmlString = new RouteDetailsXmlString(1001L, 1, 5001L, "Approval step 1",
				"Y");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, routeDetailsXmlString.toString());
	}

}
