package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserListReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetUserListReq req = new GetUserListReq();

		req.setConfigKeys("KEY1,KEY2");
		req.setUserType("ADMIN");

		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("ADMIN", req.getUserType());
	}

	@Test
	public void testParameterizedConstructor() {
		GetUserListReq req = new GetUserListReq("KEY1,KEY2", "ADMIN");

		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("ADMIN", req.getUserType());
	}

	@Test
	void testToString() {
		GetUserListReq req = new GetUserListReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
