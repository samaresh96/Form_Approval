package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AFCommentDataRespTest {

	@Test
	public void testNoArgsConstructor() {
		AFCommentDataResp obj = new AFCommentDataResp();
		assertNotNull(obj);
		assertEquals(0L, obj.getId());
		assertEquals(0L, obj.getFormNo());
		assertEquals(0L, obj.getRoutingId());
		assertNull(obj.getAppvComment());
		assertEquals(0L, obj.getCommentedBy());
		assertNull(obj.getCommentedByName());
		assertNull(obj.getCommentedOn());
	}

	@Test
	public void testAllArgsConstructor() {
		AFCommentDataResp obj = new AFCommentDataResp(1L, 100L, 200L, "Approved", 50L, "John Doe",
				"2026-02-20T10:00:00");

		assertEquals(1L, obj.getId());
		assertEquals(100L, obj.getFormNo());
		assertEquals(200L, obj.getRoutingId());
		assertEquals("Approved", obj.getAppvComment());
		assertEquals(50L, obj.getCommentedBy());
		assertEquals("John Doe", obj.getCommentedByName());
		assertEquals("2026-02-20T10:00:00", obj.getCommentedOn());
	}

	@Test
	public void testGetterSetter() {
		AFCommentDataResp obj = new AFCommentDataResp();

		obj.setId(10L);
		obj.setFormNo(101L);
		obj.setRoutingId(201L);
		obj.setAppvComment("Pending");
		obj.setCommentedBy(60L);
		obj.setCommentedByName("Jane Doe");
		obj.setCommentedOn("2026-02-20T11:00:00");

		assertEquals(10L, obj.getId());
		assertEquals(101L, obj.getFormNo());
		assertEquals(201L, obj.getRoutingId());
		assertEquals("Pending", obj.getAppvComment());
		assertEquals(60L, obj.getCommentedBy());
		assertEquals("Jane Doe", obj.getCommentedByName());
		assertEquals("2026-02-20T11:00:00", obj.getCommentedOn());
	}

	@Test
	void testToString() {
		AFCommentDataResp obj = new AFCommentDataResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
