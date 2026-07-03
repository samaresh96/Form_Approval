package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.AFCommentReq;

@SpringBootTest
class AFCommentRespTest {

	@Test
	public void testNoArgsConstructor() {
		AFCommentResp obj = new AFCommentResp();
		assertNotNull(obj);
		assertFalse(obj.isSuccess());
		assertNull(obj.getMessage());
		assertNull(obj.getAccessedOn());
		assertNull(obj.getActionFormCmntList());
	}

	@Test
	public void testAllArgsConstructor() {
		AFCommentDataResp data1 = new AFCommentDataResp();
		AFCommentDataResp data2 = new AFCommentDataResp();
		List<AFCommentDataResp> dataList = Arrays.asList(data1, data2);

		AFCommentResp obj = new AFCommentResp(true, "Success", "2026-02-20T10:00:00", dataList);

		assertTrue(obj.isSuccess());
		assertEquals("Success", obj.getMessage());
		assertEquals("2026-02-20T10:00:00", obj.getAccessedOn());
		assertEquals(2, obj.getActionFormCmntList().size());
	}

	@Test
	public void testGetterSetter() {
		AFCommentResp obj = new AFCommentResp();

		obj.setSuccess(true);
		obj.setMessage("Test message");
		obj.setAccessedOn("2026-02-20T11:00:00");
		AFCommentDataResp data = new AFCommentDataResp();
		obj.setActionFormCmntList(Arrays.asList(data));

		assertTrue(obj.isSuccess());
		assertEquals("Test message", obj.getMessage());
		assertEquals("2026-02-20T11:00:00", obj.getAccessedOn());
		assertEquals(1, obj.getActionFormCmntList().size());
	}

	@Test
	void testToString() {
		AFCommentResp obj = new AFCommentResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
