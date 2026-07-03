package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AFCommentReqTest {

	@Test
	public void testNoArgsConstructor() {
		AFCommentReq obj = new AFCommentReq();
		assertNotNull(obj);
		assertEquals(0L, obj.getFormNo());
	}

	@Test
	public void testAllArgsConstructor() {
		AFCommentReq obj = new AFCommentReq(123L);
		assertEquals(123L, obj.getFormNo());
	}

	@Test
	public void testGetterSetter() {
		AFCommentReq obj = new AFCommentReq();
		obj.setFormNo(456L);
		assertEquals(456L, obj.getFormNo());
	}

	@Test
	void testToString() {
		AFCommentReq obj = new AFCommentReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
