package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserRouteRespTest {
	private GetUserRouteResp getUserRouteResp;

	@Before
	public void setUp() {
		getUserRouteResp = new GetUserRouteResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getUserRouteResp);
	}

	@Test
	public void testParameterizedConstructor() {
		GetUserRouteResp resp = new GetUserRouteResp(1001L, 1L, "user123", "John Doe", "5");

		assertEquals(1001L, resp.getuId());
		assertEquals(1L, resp.getSlNo());
		assertEquals("user123", resp.getUserId());
		assertEquals("John Doe", resp.getUserName());
		assertEquals("5", resp.getTotalRoutes());
	}

	@Test
	public void testGettersAndSetters() {
		GetUserRouteResp getUserRouteResp = new GetUserRouteResp(1001L, 1L, "user123", "John Doe", "5");
		getUserRouteResp.setuId(2002L);
		getUserRouteResp.setSlNo(2L);
		getUserRouteResp.setUserId("user456");
		getUserRouteResp.setUserName("Jane Smith");
		getUserRouteResp.setTotalRoutes("10");

		assertEquals(2002L, getUserRouteResp.getuId());
		assertEquals(2L, getUserRouteResp.getSlNo());
		assertEquals("user456", getUserRouteResp.getUserId());
		assertEquals("Jane Smith", getUserRouteResp.getUserName());
		assertEquals("10", getUserRouteResp.getTotalRoutes());
	}

	@Test
	void testToString() {
		GetUserRouteResp getUserRouteResp = new GetUserRouteResp(1001L, 1L, "user123", "John Doe", "5");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, getUserRouteResp.toString());
	}

}
