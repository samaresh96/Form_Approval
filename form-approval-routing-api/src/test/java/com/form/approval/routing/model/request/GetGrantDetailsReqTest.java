package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetGrantDetailsReqTest {

	@Test
	public void testDefaultConstructor() {
		GetGrantDetailsReq req = new GetGrantDetailsReq();
		assertNotNull(req);
	}

	@Test
	public void testParameterizedConstructor() {
		GetGrantDetailsReq req = new GetGrantDetailsReq(12345L);

		assertEquals(12345L, req.getFormNo());
	}

	@Test
	public void testGetterAndSetter() {
		GetGrantDetailsReq req = new GetGrantDetailsReq();

		req.setFormNo(67890L);

		assertEquals(67890L, req.getFormNo());
	}

	@Test
	void testToString() {
		GetGrantDetailsReq req = new GetGrantDetailsReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
