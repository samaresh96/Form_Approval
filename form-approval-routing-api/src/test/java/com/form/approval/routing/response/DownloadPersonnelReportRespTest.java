package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class DownloadPersonnelReportRespTest {

	@Test
	public void testNoArgsConstructor() {
		DownloadPersonnelReportResp resp = new DownloadPersonnelReportResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructor() {

		List<PersonnelReportResp> list = new ArrayList<>();
		list.add(new PersonnelReportResp("John Doe", "Manager", "NY", "2025-01-01", "75000.0", "Internal", "Promotion"));

		DownloadPersonnelReportResp resp = new DownloadPersonnelReportResp(true, "Success", "2025-02-01", list);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2025-02-01", resp.getAccessedOn());
		assertEquals(1, resp.getDownloadPersonnelReportList().size());
		assertEquals("John Doe", resp.getDownloadPersonnelReportList().get(0).getName());
	}

	@Test
	public void testGettersAndSetters() {

		DownloadPersonnelReportResp resp = new DownloadPersonnelReportResp();

		List<PersonnelReportResp> list = new ArrayList<>();
		list.add(new PersonnelReportResp());

		resp.setSuccess(false);
		resp.setMessage("Failed");
		resp.setAccessedOn("2026-01-01");
		resp.setDownloadPersonnelReportList(list);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-01", resp.getAccessedOn());
		assertEquals(1, resp.getDownloadPersonnelReportList().size());
	}

	@Test
	void testToString() {
		DownloadPersonnelReportResp resp = new DownloadPersonnelReportResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
