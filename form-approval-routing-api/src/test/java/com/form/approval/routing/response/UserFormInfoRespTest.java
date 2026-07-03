package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserFormInfoRespTest {

	private UserFormInfoResp resp;

	@Before
	public void setUp() {
		resp = new UserFormInfoResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		UserFormInfoResp response = new UserFormInfoResp(1L, "Form Name", "FN", "Short Description", "TypeA");

		assertEquals(1L, response.getFormInfoId());
		assertEquals("Form Name", response.getFormName());
		assertEquals("FN", response.getFormAbbreviation());
		assertEquals("Short Description", response.getFormShortDescp());
		assertEquals("TypeA", response.getFormType());
	}

	@Test
	public void testGettersAndSetters() {
		UserFormInfoResp resp = new UserFormInfoResp();
		resp.setFormInfoId(2L);
		resp.setFormName("Another Form");
		resp.setFormAbbreviation("AF");
		resp.setFormShortDescp("Another Description");
		resp.setFormType("TypeB");

		assertEquals(2L, resp.getFormInfoId());
		assertEquals("Another Form", resp.getFormName());
		assertEquals("AF", resp.getFormAbbreviation());
		assertEquals("Another Description", resp.getFormShortDescp());
		assertEquals("TypeB", resp.getFormType());
	}

	@Test
	void testToString() {
		UserFormInfoResp resp = new UserFormInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
