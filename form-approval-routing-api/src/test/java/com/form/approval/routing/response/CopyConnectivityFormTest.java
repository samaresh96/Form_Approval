package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CopyConnectivityFormTest {

	@Test
	void testDefaultConstructor() {
		CopyConnectivityForm form = new CopyConnectivityForm();

		assertFalse(form.isSuccess());
		assertNull(form.getMessage());
		assertNull(form.getAccessedOn());
		assertEquals(0L, form.getId());
		assertNull(form.getConnectivityFormDetailsResp());
	}

	@Test
	void testParameterizedConstructorWithoutDetails() {
		CopyConnectivityForm form = new CopyConnectivityForm(true, "Success", "2026-05-22", 123L);

		assertTrue(form.isSuccess());
		assertEquals("Success", form.getMessage());
		assertEquals("2026-05-22", form.getAccessedOn());
		assertEquals(123L, form.getId());
		assertNull(form.getConnectivityFormDetailsResp());
	}

	@Test
	void testParameterizedConstructorWithDetails() {
		ConnectivityFormDetailsFinalResp details = new ConnectivityFormDetailsFinalResp();
		CopyConnectivityForm form = new CopyConnectivityForm(true, "Done", "2026-05-22", 456L, details);

		assertTrue(form.isSuccess());
		assertEquals("Done", form.getMessage());
		assertEquals("2026-05-22", form.getAccessedOn());
		assertEquals(456L, form.getId());
		assertEquals(details, form.getConnectivityFormDetailsResp());
	}

	@Test
	void testSettersAndGetters() {
		CopyConnectivityForm form = new CopyConnectivityForm();

		ConnectivityFormDetailsFinalResp details = new ConnectivityFormDetailsFinalResp();
		form.setSuccess(true);
		form.setMessage("Updated");
		form.setAccessedOn("2026-06-01");
		form.setId(789L);
		form.setConnectivityFormDetailsResp(details);

		assertTrue(form.isSuccess());
		assertEquals("Updated", form.getMessage());
		assertEquals("2026-06-01", form.getAccessedOn());
		assertEquals(789L, form.getId());
		assertEquals(details, form.getConnectivityFormDetailsResp());
	}

	@Test
	void testToString() {
		ConnectivityFormDetailsFinalResp details = new ConnectivityFormDetailsFinalResp();
		CopyConnectivityForm form = new CopyConnectivityForm(true, "Msg", "2026-05-22", 101L, details);

		String str = form.toString();
		assertNotNull(str);
		assertTrue(str.contains("CopyConnectivityForm"));
		assertTrue(str.contains("Msg"));
		assertTrue(str.contains("101"));
	}
}