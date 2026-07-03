package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FormSubFolderRespTest {

	private FormSubFolderResp subFolderResp;

	@Before
	public void setUp() {
		subFolderResp = new FormSubFolderResp();
	}

	@Test
	public void testSettersAndGetters() {
		FormSubFolderResp subFolderResp = new FormSubFolderResp();
		subFolderResp.setId(1L);
		subFolderResp.setSubFolder("Finance");
		subFolderResp.setDescription("Finance related forms");

		assertEquals(1L, subFolderResp.getId());
		assertEquals("Finance", subFolderResp.getSubFolder());
		assertEquals("Finance related forms", subFolderResp.getDescription());
	}

	@Test
	public void testParameterizedConstructor() {
		FormSubFolderResp resp = new FormSubFolderResp(10L, "HR", "Human Resource forms");

		assertEquals(10L, resp.getId());
		assertEquals("HR", resp.getSubFolder());
		assertEquals("Human Resource forms", resp.getDescription());
	}

	@Test
	void testToString() {
		FormSubFolderResp resp = new FormSubFolderResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}
}
