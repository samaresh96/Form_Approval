package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateUserFormDetailsReqTest {

	private UpdateUserFormDetailsReq updateUserFormDetailsReq;

	@Before
	public void setUp() {
		updateUserFormDetailsReq = new UpdateUserFormDetailsReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(updateUserFormDetailsReq);
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateUserFormDetailsReq req = new UpdateUserFormDetailsReq("Y", 1001L, "FORM_TYPE_1", "avbhtstg");

		assertEquals("Y", req.getIndicator());
		assertEquals(1001L, req.getUserId());
		assertEquals("FORM_TYPE_1", req.getFormType());
	}

	@Test
	public void testGettersAndSetters() {
		UpdateUserFormDetailsReq updateUserFormDetailsReq = new UpdateUserFormDetailsReq("Y", 1001L, "FORM_TYPE_1",
				"avbhtstg");
		updateUserFormDetailsReq.setIndicator("N");
		updateUserFormDetailsReq.setUserId(2002L);
		updateUserFormDetailsReq.setFormType("FORM_TYPE_2");

		assertEquals("N", updateUserFormDetailsReq.getIndicator());
		assertEquals(2002L, updateUserFormDetailsReq.getUserId());
		assertEquals("FORM_TYPE_2", updateUserFormDetailsReq.getFormType());
	}

	@Test
	void testToString() {
		UpdateUserFormDetailsReq req = new UpdateUserFormDetailsReq("Y", 1001L, "FORM_TYPE_1", "avbhtstg");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
