package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PageLoadRequestTest {

	private PageLoadRequest pageLoadRequest;

	@Before
	public void setUp() {
		pageLoadRequest = new PageLoadRequest();
	}

	@Test
	public void testDefaultConstructorAndSetterGetter() {
		PageLoadRequest request = new PageLoadRequest();

		request.setConfigKeys("KEY1,KEY2,KEY3");

		assertEquals("KEY1,KEY2,KEY3", request.getConfigKeys());
	}

	@Test
	public void testParameterizedConstructor() {
		PageLoadRequest request = new PageLoadRequest("CONFIG_A");

		assertEquals("CONFIG_A", request.getConfigKeys());
	}

	@Test
	void testToString() {
		PageLoadRequest req = new PageLoadRequest("CFG_KEY_1");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
