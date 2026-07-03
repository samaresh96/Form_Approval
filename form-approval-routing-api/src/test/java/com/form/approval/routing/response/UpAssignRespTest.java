package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class UpAssignRespTest {

	@Test
	void testDefaultConstructor() {
		UpAssignResp resp = new UpAssignResp();

		assertFalse(resp.isSuccess());
		assertNull(resp.getMessage());
		assertNull(resp.getAccessedOn());
		assertNull(resp.getAssignmentList());
	}

	@Test
	void testParameterizedConstructor() {
		List<UpcAssngResp> assignments = new ArrayList<>();
		assignments.add(new UpcAssngResp(1L, "2026-05-22", "C123", "Q456", "LocA", "DestB"));

		UpAssignResp resp = new UpAssignResp(true, "Success", "2026-05-22", assignments);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-05-22", resp.getAccessedOn());
		assertEquals(assignments, resp.getAssignmentList());
	}

	@Test
	void testSettersAndGetters() {
		UpAssignResp resp = new UpAssignResp();
		List<UpcAssngResp> assignments = new ArrayList<>();
		assignments.add(new UpcAssngResp(2L, "2026-06-01", "C789", "Q101", "LocB", "DestC"));

		resp.setSuccess(true);
		resp.setMessage("Updated");
		resp.setAccessedOn("2026-06-01");
		resp.setAssignmentList(assignments);

		assertTrue(resp.isSuccess());
		assertEquals("Updated", resp.getMessage());
		assertEquals("2026-06-01", resp.getAccessedOn());
		assertEquals(assignments, resp.getAssignmentList());
	}

	@Test
	void testToString() {
		List<UpcAssngResp> assignments = new ArrayList<>();
		assignments.add(new UpcAssngResp(3L, "2026-07-01", "C111", "Q222", "LocX", "DestY"));

		UpAssignResp resp = new UpAssignResp(true, "Message", "2026-07-01", assignments);

		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("UpAssignResp"));
		assertTrue(str.contains("Message"));
		assertTrue(str.contains("assignmentList"));
	}
}