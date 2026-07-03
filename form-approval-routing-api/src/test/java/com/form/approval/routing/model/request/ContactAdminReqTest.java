package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ContactAdminReqTest {

	@Test
	public void testNoArgsConstructor() {
		ContactAdminReq obj = new ContactAdminReq();
		assertNotNull(obj);
		assertNull(obj.getConfigKeys());
	}

	@Test
	public void testAllArgsConstructor() {
		ContactAdminReq obj = new ContactAdminReq("CONFIG_ABC");
		assertEquals("CONFIG_ABC", obj.getConfigKeys());
	}

	@Test
	public void testGetterSetter() {
		ContactAdminReq obj = new ContactAdminReq();
		obj.setConfigKeys("CONFIG_XYZ");
		assertEquals("CONFIG_XYZ", obj.getConfigKeys());
	}

	@Test
	void testToString() {
		ContactAdminReq obj = new ContactAdminReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
