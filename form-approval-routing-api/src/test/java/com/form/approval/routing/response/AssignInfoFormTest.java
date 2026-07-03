package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AssignInfoFormTest {

	private AssignInfoForm assignInfoForm;

	@Before
	public void setUp() {
		assignInfoForm = new AssignInfoForm();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(assignInfoForm);
	}

	@Test
	public void testParameterizedConstructor() {
		AssignInfoForm form = new AssignInfoForm(1L, "user123", "John Doe", "FORM_A", "EFORM_X");

		assertEquals(1L, form.getId());
		assertEquals("user123", form.getUserId());
		assertEquals("John Doe", form.getUserName());
		assertEquals("FORM_A", form.getFormType());
		assertEquals("EFORM_X", form.getFormType());
	}

	@Test
	public void testGettersAndSetters() {
		AssignInfoForm assignInfoForm = new AssignInfoForm(1L, "user123", "John Doe", "FORM_A", "EFORM_X");
		assignInfoForm.setId(10L);
		assignInfoForm.setUserId("user456");
		assignInfoForm.setUserName("Jane Smith");
		assignInfoForm.setFormType("FORM_B");
		assignInfoForm.setFormType("EFORM_Y");

		assertEquals(10L, assignInfoForm.getId());
		assertEquals("user456", assignInfoForm.getUserId());
		assertEquals("Jane Smith", assignInfoForm.getUserName());
		assertEquals("FORM_B", assignInfoForm.getFormType());
		assertEquals("EFORM_Y", assignInfoForm.geteFormType());
	}

	@Test
	void testToString() {
		AssignInfoForm assignInfoForm = new AssignInfoForm(1L, "user123", "John Doe", "FORM_A", "EFORM_X");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, assignInfoForm.toString());
	}

}
