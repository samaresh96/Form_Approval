package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LocSumryReqTest {

	@Test
	public void testNoArgsConstructor() {
		LocSumryReq req = new LocSumryReq();
		assertNotNull(req);
	}

	@Test
	public void testParameterizedConstructor() {
		LocSumryReq req = new LocSumryReq(100);
		assertEquals(100, req.getLocationId());
	}

	@Test
	public void testGetterAndSetter() {
		LocSumryReq req = new LocSumryReq();
		req.setLocationId(200);
		assertEquals(200, req.getLocationId());
	}

	@Test
	void testToString() {
		LocSumryReq req = new LocSumryReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
