package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetRouteInfoReqTest {

	@Test
	public void testDefaultConstructor() {
		GetRouteInfoReq req = new GetRouteInfoReq();
		assertNotNull(req);
	}

	@Test
	public void testGettersAndSetters() {
		GetRouteInfoReq req = new GetRouteInfoReq();

		long uId = 1001L;
		String userId = "user123";
		int pageSize = 20;
		int pageNumber = 2;
		String configKeys = "KEY1,KEY2";

		req.setuId(uId);
		req.setUserId(userId);
		req.setPageSize(pageSize);
		req.setPageNumber(pageNumber);
		req.setConfigKeys(configKeys);

		assertEquals(uId, req.getuId());
		assertEquals(userId, req.getUserId());
		assertEquals(pageSize, req.getPageSize());
		assertEquals(pageNumber, req.getPageNumber());
		assertEquals(configKeys, req.getConfigKeys());
	}

	@Test
	public void testParameterizedConstructor() {
		long uId = 1001L;
		String userId = "user123";
		int pageSize = 10;
		int pageNumber = 1;
		String configKeys = "KEY1,KEY2";

		GetRouteInfoReq req = new GetRouteInfoReq(uId, userId, pageSize, pageNumber, configKeys, configKeys);

		assertEquals(uId, req.getuId());
		assertEquals(userId, req.getUserId());
		assertEquals(pageSize, req.getPageSize());
		assertEquals(pageNumber, req.getPageNumber());
		assertEquals(configKeys, req.getConfigKeys());
	}

	@Test
	void testToString() {
		GetRouteInfoReq req = new GetRouteInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
