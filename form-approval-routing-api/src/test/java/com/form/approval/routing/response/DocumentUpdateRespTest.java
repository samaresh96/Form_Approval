package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DocumentUpdateRespTest {

	private DocumentUpdateResp documentUpdateResp;

	@Before
	public void setUp() {
		documentUpdateResp = new DocumentUpdateResp();
	}

	@Test
	public void testSettersAndGetters() {
		DocumentUpdateResp documentUpdateResp = new DocumentUpdateResp();
		documentUpdateResp.setId(1L);
		documentUpdateResp.setUpdatedOn("2026-01-21");

		assertEquals(1L, documentUpdateResp.getId());
		assertEquals("2026-01-21", documentUpdateResp.getUpdatedOn());
	}

	@Test
	public void testParameterizedConstructor() {
		DocumentUpdateResp resp = new DocumentUpdateResp(100L, "2026-01-22");

		assertEquals(100L, resp.getId());
		assertEquals("2026-01-22", resp.getUpdatedOn());
	}

	@Test
	void testToString() {
		DocumentUpdateResp documentUpdateResp = new DocumentUpdateResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, documentUpdateResp.toString());
	}

}
