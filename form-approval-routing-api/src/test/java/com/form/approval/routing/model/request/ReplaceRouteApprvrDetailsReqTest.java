package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ReplaceRouteApprvrDetailsReqTest {

	private ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq;

	@Before
	public void setUp() {
		replaceRouteApprvrDetailsReq = new ReplaceRouteApprvrDetailsReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(replaceRouteApprvrDetailsReq);
	}

	@Test
	public void testParameterizedConstructor() {
		ReplaceRouteApprvrDetailsReq req = new ReplaceRouteApprvrDetailsReq("101,102", 1001L);

		assertEquals("101,102", req.getRouteDetailIds());
		assertEquals(1001L, req.getApproverId());
	}

	@Test
	public void testGettersAndSetters() {
		ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq = new ReplaceRouteApprvrDetailsReq("101,102", 1001L);
		replaceRouteApprvrDetailsReq.setRouteDetailIds("201,202");
		replaceRouteApprvrDetailsReq.setApproverId(2002L);

		assertEquals("201,202", replaceRouteApprvrDetailsReq.getRouteDetailIds());
		assertEquals(2002L, replaceRouteApprvrDetailsReq.getApproverId());
	}

	@Test
	void testToString() {
		ReplaceRouteApprvrDetailsReq req = new ReplaceRouteApprvrDetailsReq("101,102", 1001L);
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}
}
