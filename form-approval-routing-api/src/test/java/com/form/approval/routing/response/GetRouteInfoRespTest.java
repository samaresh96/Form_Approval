package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetRouteInfoRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetRouteInfoResp request = new GetRouteInfoResp();

		request.setuId(5L);
		request.setApproverId("key1,key2");
		request.setUserName("user");
		request.setTotalRoutes("new");

		assertEquals(5L, request.getuId());
		assertEquals("key1,key2", request.getApproverId());
		assertEquals("user", request.getUserName());
		assertEquals("new", request.getTotalRoutes());

	}

	@Test
	public void testAllArgsConstructor() {
		GetRouteInfoResp request = new GetRouteInfoResp(1L, 5L, "key1,key2", "user", "new");

		assertEquals(5L, request.getuId());
		assertEquals("key1,key2", request.getApproverId());
		assertEquals("key1,key2", request.getUserName());
		assertEquals("key1,key2", request.getTotalRoutes());

	}

	@Test
	void testToString() {
		GetRouteInfoResp request = new GetRouteInfoResp(1L, 5L, "key1,key2", "user", "new");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, request.toString());
	}

}
