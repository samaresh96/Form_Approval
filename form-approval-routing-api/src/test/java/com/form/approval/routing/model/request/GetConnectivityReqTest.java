package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetConnectivityReqTest {

	@Test
	void testNoArgsConstructor() {
		GetConnectivityReq req = new GetConnectivityReq();
		assertNotNull(req);
	}

	@Test
	void testSettersAndGetters() {

		GetConnectivityReq req = new GetConnectivityReq();

		req.setId(1L);
		req.setFormNo(100L);
		req.setPageSize(10);
		req.setPageNumber(2);
		req.setUserId(500L);
		req.setCallFrom("UI");
		req.setConfigKeys("CFG");
		req.setDisplayValue("DISPLAY");
		req.setRouteType("TYPE");
		req.setLoggedInUserId("user1");
		req.setAlternateApproverIds("101,102");
		req.setRouteNo(200L);
		req.setFormId(300L);
		req.setTitle("Test Title");
		req.setSearchUserId(400L);
		req.setStatusAbbrev("APP");
		req.setRoutedApproverId(600L);
		req.setSearchDateFor("CREATED");
		req.setStartDate("2026-01-01");
		req.setEndDate("2026-01-31");
		req.setLookupType("FULL");
		req.setFormInfoType("INFO");
		req.setBulkApproveUserType("ADMIN");

		assertEquals(1L, req.getId());
		assertEquals(100L, req.getFormNo());
		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(500L, req.getUserId());
		assertEquals("UI", req.getCallFrom());
		assertEquals("CFG", req.getConfigKeys());
		assertEquals("DISPLAY", req.getDisplayValue());
		assertEquals("TYPE", req.getRouteType());
		assertEquals("user1", req.getLoggedInUserId());
		assertEquals("101,102", req.getAlternateApproverIds());
		assertEquals(200L, req.getRouteNo());
		assertEquals(300L, req.getFormId());
		assertEquals("Test Title", req.getTitle());
		assertEquals(400L, req.getSearchUserId());
		assertEquals("APP", req.getStatusAbbrev());
		assertEquals(600L, req.getRoutedApproverId());
		assertEquals("CREATED", req.getSearchDateFor());
		assertEquals("2026-01-01", req.getStartDate());
		assertEquals("2026-01-31", req.getEndDate());
		assertEquals("FULL", req.getLookupType());
		assertEquals("INFO", req.getFormInfoType());
		assertEquals("ADMIN", req.getBulkApproveUserType());
	}

	@Test
	void testAllArgsConstructor() {

		GetConnectivityReq req = new GetConnectivityReq(1L, 100L, 10, 2, 500L, "UI", "CFG", "DISPLAY", "TYPE", "user1",
				"101,102", 200L, 300L, "Test Title", 400L, "APP", 600L, "CREATED", "2026-01-01", "2026-01-31", "FULL",
				"INFO", "ADMIN");

		assertEquals(1L, req.getId());
		assertEquals(100L, req.getFormNo());
		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals("UI", req.getCallFrom());
		assertEquals("TYPE", req.getRouteType());
		assertEquals("Test Title", req.getTitle());
		assertEquals("ADMIN", req.getBulkApproveUserType());
	}

	@Test
	void testToString() {

		GetConnectivityReq req = new GetConnectivityReq();
		req.setId(1L);
		req.setFormNo(100L);
		req.setPageSize(10);
		req.setPageNumber(2);
		req.setUserId(500L);
		req.setCallFrom("UI");
		req.setRouteType("TYPE");

		String result = req.toString();

		assertNotNull(result);
		assertTrue(result.contains("id=1"));
		assertTrue(result.contains("formNo=100"));
		assertTrue(result.contains("pageSize=10"));
		assertTrue(result.contains("pageNumber=2"));
		assertTrue(result.contains("callFrom=UI"));
		assertTrue(result.contains("routeType=TYPE"));
	}
}